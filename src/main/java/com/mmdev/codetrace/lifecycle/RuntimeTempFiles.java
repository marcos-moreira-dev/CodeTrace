package com.mmdev.codetrace.lifecycle;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.nio.file.StandardOpenOption;
import java.util.Base64;
import java.util.UUID;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Owns only files created by this live scope. No discovery, glob deletion,
 * recursive traversal or adoption of pre-existing files is permitted.
 * A unique directory separates simultaneous JVMs. Recovery after a crash,
 * Windows native reparse checks and recovery of previous scopes are separate work.
 */
public final class RuntimeTempFiles {
    private final Path base;
    private Path directory;
    private BasicFileAttributes directoryIdentity;
    private final Map<Path, BasicFileAttributes> owned = new HashMap<>();
    static final String JOURNAL_NAME = ".codetrace-owner-v1";
    // On POSIX, closing another channel to the same inode can release
    // process-associated file locks. Never probe a locally owned journal.
    static final Object JOURNAL_MONITOR = new Object();
    private static final java.util.Set<Path> LIVE_JOURNALS = new java.util.HashSet<>();

    static boolean hasLocalJournal(Path journal) {
        synchronized (JOURNAL_MONITOR) {
            return LIVE_JOURNALS.contains(journal);
        }
    }
    private Path journal;
    private BasicFileAttributes journalIdentity;
    private FileChannel journalChannel;
    private FileLock lease;
    private boolean sealed;
    private boolean journalFaulted;
    private final java.util.Set<UUID> externalConsumers = new java.util.HashSet<>();

    public RuntimeTempFiles(Path base) {
        this.base = Objects.requireNonNull(base).toAbsolutePath().normalize();
    }

    private static final class Shared {
        static final RuntimeTempFiles INSTANCE = new RuntimeTempFiles(
                Path.of(System.getProperty("java.io.tmpdir")));
    }

    public static RuntimeTempFiles shared() { return Shared.INSTANCE; }

    public synchronized Path create(String prefix, String suffix) throws IOException {
        if (directory == null) initialize();
        verifyDirectory();
        if (sealed || journalFaulted) throw new IOException("Temporary scope unavailable");
        verifyLease();
        Path file = Files.createTempFile(directory, prefix, suffix);
        BasicFileAttributes identity = ordinary(file, false);
        owned.put(file, identity);
        // An incomplete journal never grants authority to a later recovery.
        // If writing fails, leave the file registered rather than guessing.
        append("CREATE " + token(file.getFileName().toString()) + " "
                + token(identity.creationTime().toString()) + " "
                + token(String.valueOf(identity.fileKey())));
        return file;
    }

    /** Persist the intent before spawning a native consumer. A crash between
     * spawn and PID registration still leaves an unresolved intent. */
    public synchronized UUID beginExternalConsumer() throws IOException {
        verifyDirectory();
        verifyLease();
        if (sealed || journalFaulted) throw new IOException("Temporary scope unavailable");
        UUID id = UUID.randomUUID();
        append("EXTERNAL_BEGIN " + id);
        externalConsumers.add(id);
        return id;
    }

    public synchronized void externalConsumerStarted(UUID id, Process process) throws IOException {
        if (!externalConsumers.contains(id)) throw new IOException("Unknown consumer");
        append("EXTERNAL_PID " + id + " " + process.pid() + " "
                + token(process.info().startInstant().map(Object::toString).orElse("unknown")));
    }

    /** Call only after bounded reaping, or if starting the process failed. */
    public synchronized void endExternalConsumer(UUID id) throws IOException {
        if (id == null) return;
        if (!externalConsumers.contains(id)) throw new IOException("Unknown consumer");
        append("EXTERNAL_END " + id);
        externalConsumers.remove(id);
    }

    /**
     * Release an exact creation record only after its consumer has stopped.
     * Unknown/replaced paths are never adopted. Failure preserves the record.
     */
    public synchronized void release(Path file) throws IOException {
        if (file == null) return;
        if (journalFaulted) throw new IOException("Temporary ownership journal faulted; file retained");
        Path path = file.toAbsolutePath().normalize();
        BasicFileAttributes original = owned.get(path);
        if (original == null) throw new IOException("Unowned temporary: " + path);
        verifyDirectory();
        verifyLease();
        try {
            BasicFileAttributes current = ordinary(path, false);
            if (!sameIdentity(original, current))
                throw new IOException("Temporary identity changed: " + path);
            Files.delete(path);
        } catch (java.nio.file.NoSuchFileException absent) {
            // A missing registered file needs no deletion.
        }
        owned.remove(path);
        append("RELEASE " + token(path.getFileName().toString()));
    }

    /**
     * Remove only this scope's journal and empty directory. Unknown entries
     * and outstanding tasks are retained. CV05 must not adopt this journal
     * format for deletion without a separately verified recovery protocol.
     */
    public synchronized boolean closeIfEmpty() throws IOException {
        if (directory == null) return true;
        if (!owned.isEmpty() || !externalConsumers.isEmpty()) return false;
        if (journalFaulted) {
            // A partial journal is evidence, not a completed scope.
            closeLease();
            return false;
        }
        verifyDirectory();
        try (var children = Files.list(directory)) {
            if (children.anyMatch(path -> !path.equals(journal))) return false;
        }
        if (!sealed) {
            verifyLease();
            append("CLOSE");
            sealed = true;
            closeLease();
        }
        if (journal != null && Files.exists(journal, LinkOption.NOFOLLOW_LINKS)) {
            if (!sameIdentity(journalIdentity, ordinary(journal, false)))
                throw new IOException("Temporary journal identity changed");
            Files.delete(journal);
        }
        try {
            Files.delete(directory);
        } catch (java.nio.file.DirectoryNotEmptyException unknown) {
            return false;
        }
        directory = null;
        directoryIdentity = null;
        journal = null;
        journalIdentity = null;
        sealed = false;
        return true;
    }

    private void initialize() throws IOException {
        synchronized (JOURNAL_MONITOR) {
            initializeWithMonitor();
        }
    }

    private void initializeWithMonitor() throws IOException {
        Path realBase = base.toRealPath();
        directory = Files.createTempDirectory(realBase, "codetrace-runtime-");
        directoryIdentity = ordinary(directory, true);
        journal = directory.resolve(JOURNAL_NAME);
        LIVE_JOURNALS.add(journal);
        try {
            journalChannel = FileChannel.open(journal, StandardOpenOption.CREATE_NEW,
                    StandardOpenOption.READ, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);
            journalIdentity = ordinary(journal, false);
            lease = journalChannel.tryLock();
            if (lease == null) throw new IOException("Temporary scope already leased");
            append("CODETRACE_RUNTIME_V1 " + UUID.randomUUID() + " "
                    + ProcessHandle.current().pid() + " "
                    + token(ProcessHandle.current().info().startInstant()
                            .map(Object::toString).orElse("unknown")));
        } catch (IOException | RuntimeException failure) {
            // A partial initialization is not a recoverable scope. Keep it
            // for inspection rather than removing unidentified contents.
            sealed = true;
            journalFaulted = true;
            try { closeLease(); }
            catch (IOException cleanup) { failure.addSuppressed(cleanup); }
            throw failure;
        }
    }

    private void verifyLease() throws IOException {
        if (lease == null || !lease.isValid() || journalChannel == null
                || !journalChannel.isOpen()
                || !sameIdentity(journalIdentity, ordinary(journal, false)))
            throw new IOException("Temporary ownership journal or lease unavailable");
    }

    private void append(String line) throws IOException {
        if (journalFaulted) throw new IOException("Temporary ownership journal faulted");
        // A worker interrupted during cancellation must still be able to
        // record a completed reap; restore the interruption for its caller.
        boolean interrupted = Thread.interrupted();
        try {
            verifyLease();
            ByteBuffer bytes = StandardCharsets.UTF_8.encode(line + "\n");
            journalChannel.position(journalChannel.size());
            while (bytes.hasRemaining()) journalChannel.write(bytes);
            journalChannel.force(true);
        } catch (IOException | RuntimeException failure) {
            journalFaulted = true;
            throw failure;
        } finally {
            if (interrupted) Thread.currentThread().interrupt();
        }
    }

    private void closeLease() throws IOException {
        synchronized (JOURNAL_MONITOR) {
            try {
                if (lease != null) lease.release();
            } finally {
                lease = null;
                if (journalChannel != null) {
                    try { journalChannel.close(); }
                    finally { journalChannel = null; }
                }
            }
            // If closing raised an exception, keep the registry entry and
            // leave subsequent inspection conservative.
            LIVE_JOURNALS.remove(journal);
        }
    }

    private static String token(String value) {
        return Base64.getUrlEncoder().withoutPadding()
                .encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private void verifyDirectory() throws IOException {
        if (directory == null || !sameIdentity(directoryIdentity, ordinary(directory, true)))
            throw new IOException("Runtime temporary directory changed");
    }

    private static BasicFileAttributes ordinary(Path path, boolean directory) throws IOException {
        BasicFileAttributes a = Files.readAttributes(path, BasicFileAttributes.class,
                LinkOption.NOFOLLOW_LINKS);
        if (a.isSymbolicLink() || a.isOther()
                || (directory ? !a.isDirectory() : !a.isRegularFile())
                || !path.equals(path.toRealPath()))
            throw new IOException("Unsafe temporary path: " + path);
        return a;
    }

    private static boolean sameIdentity(BasicFileAttributes first, BasicFileAttributes next) {
        if (first == null) return false;
        // Some Windows providers do not expose fileKey. Creation time is a
        // secondary witness for this live, newly created private directory,
        // not authority to recover historical files or defeat adversarial races.
        return first.fileKey() != null && next.fileKey() != null
                ? first.fileKey().equals(next.fileKey())
                : first.creationTime().equals(next.creationTime());
    }
}
