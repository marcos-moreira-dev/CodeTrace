package com.mmdev.codetrace.lifecycle;

import java.io.IOException;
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
 * Windows native reparse checks and persistent leases are separate work.
 */
public final class RuntimeTempFiles {
    private final Path base;
    private Path directory;
    private BasicFileAttributes directoryIdentity;
    private final Map<Path, BasicFileAttributes> owned = new HashMap<>();

    public RuntimeTempFiles(Path base) {
        this.base = Objects.requireNonNull(base).toAbsolutePath().normalize();
    }

    private static final class Shared {
        static final RuntimeTempFiles INSTANCE = new RuntimeTempFiles(
                Path.of(System.getProperty("java.io.tmpdir")));
    }

    public static RuntimeTempFiles shared() { return Shared.INSTANCE; }

    public synchronized Path create(String prefix, String suffix) throws IOException {
        if (directory == null) {
            Path realBase = base.toRealPath();
            directory = Files.createTempDirectory(realBase, "codetrace-runtime-");
            directoryIdentity = ordinary(directory, true);
        }
        verifyDirectory();
        Path file = Files.createTempFile(directory, prefix, suffix);
        owned.put(file, ordinary(file, false));
        return file;
    }

    /**
     * Release an exact creation record only after its consumer has stopped.
     * Unknown/replaced paths are never adopted. Failure preserves the record.
     */
    public synchronized void release(Path file) throws IOException {
        if (file == null) return;
        Path path = file.toAbsolutePath().normalize();
        BasicFileAttributes original = owned.get(path);
        if (original == null) throw new IOException("Unowned temporary: " + path);
        verifyDirectory();
        try {
            BasicFileAttributes current = ordinary(path, false);
            if (!sameIdentity(original, current))
                throw new IOException("Temporary identity changed: " + path);
            Files.delete(path);
        } catch (java.nio.file.NoSuchFileException absent) {
            // A missing registered file needs no deletion.
        }
        owned.remove(path);
    }

    /**
     * Remove only an empty, still-identifiable directory. Unknown contents and
     * outstanding tasks are retained, never recursively deleted.
     */
    public synchronized boolean closeIfEmpty() throws IOException {
        if (directory == null) return true;
        if (!owned.isEmpty()) return false;
        verifyDirectory();
        try {
            Files.delete(directory);
        } catch (java.nio.file.DirectoryNotEmptyException unknown) {
            return false;
        }
        directory = null;
        directoryIdentity = null;
        return true;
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
