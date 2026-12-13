package com.mmdev.codetrace.lifecycle;

import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.OverlappingFileLockException;
import java.nio.file.StandardOpenOption;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class RuntimeTempFilesTest {
    @TempDir Path base;

    @Test void scopesDoNotDeleteEachOtherOrExternalFiles() throws Exception {
        var first = new RuntimeTempFiles(base);
        var second = new RuntimeTempFiles(base);
        Path sentinel = Files.writeString(base.resolve("personal.ctrace"), "keep");
        Path a = first.create("cue-", ".wav");
        Path b = second.create("cue-", ".wav");
        assertNotEquals(a.getParent(), b.getParent());
        Files.writeString(a, "generated");
        assertThrows(IOException.class, () -> first.release(sentinel));
        assertThrows(IOException.class, () -> first.release(b));
        assertFalse(first.closeIfEmpty());
        first.release(a);
        assertTrue(first.closeIfEmpty());
        assertFalse(Files.exists(a.getParent()));
        assertTrue(Files.exists(b));
        assertEquals("keep", Files.readString(sentinel));
        second.release(b);
        assertTrue(second.closeIfEmpty());
    }

    @Test void liveScopeHasJournalAndExclusiveLease() throws Exception {
        var scope = new RuntimeTempFiles(base);
        Path file = scope.create("cue-", ".wav");
        Path journal = file.getParent().resolve(RuntimeTempFiles.JOURNAL_NAME);
        // Use a separate process for the lock probe. A second channel in
        // the same JVM is not a reliable POSIX file-lock isolation test.
        assertTrue(RuntimeTempFiles.hasLocalJournal(journal));
        assertEquals(RuntimeRecoveryInventory.Status.ACTIVE_OR_LOCKED,
                RuntimeRecoveryInventory.inspect(base).scopes().getFirst().status());
        Path output = base.resolve("probe-output.txt");
        String exe = Path.of(System.getProperty("java.home"), "bin",
                System.getProperty("os.name").toLowerCase(java.util.Locale.ROOT).contains("win")
                        ? "java.exe" : "java").toString();
        String cp = Path.of(LeaseProbe.class.getProtectionDomain().getCodeSource().getLocation().toURI()).toString();
        Process probe = new ProcessBuilder(exe, "-cp", cp, LeaseProbe.class.getName(),
                journal.toString()).redirectErrorStream(true).redirectOutput(output.toFile()).start();
        try {
            assertTrue(probe.waitFor(15, java.util.concurrent.TimeUnit.SECONDS));
            assertEquals(0, probe.exitValue(), Files.readString(output));
        } finally {
            if (probe.isAlive()) {
                probe.destroyForcibly();
                probe.waitFor(5, java.util.concurrent.TimeUnit.SECONDS);
            }
        }
        scope.release(file);
        assertTrue(Files.exists(journal));
        assertTrue(scope.closeIfEmpty());
        assertFalse(Files.exists(journal));
        assertFalse(RuntimeTempFiles.hasLocalJournal(journal));
    }

    public static final class LeaseProbe {
        public static void main(String[] args) throws Exception {
            try (FileChannel channel = FileChannel.open(Path.of(args[0]),
                    StandardOpenOption.READ, StandardOpenOption.WRITE)) {
                try (var lock = channel.tryLock()) {
                    if (lock != null) throw new AssertionError("Live journal was not exclusively leased");
                }
            } catch (IOException denied) {
                // Mandatory sharing/locking restrictions also protect it.
                System.out.println("Journal could not be opened or locked: " + denied);
            }
        }
    }

    @Test void unknownContentsPreventDirectoryRemoval() throws Exception {
        var scope = new RuntimeTempFiles(base);
        Path a = scope.create("cue-", ".wav");
        Path extra = Files.writeString(a.getParent().resolve("unknown.txt"), "keep");
        scope.release(a);
        assertFalse(scope.closeIfEmpty());
        assertEquals("keep", Files.readString(extra));
        Files.delete(extra);
        assertTrue(scope.closeIfEmpty());
        assertTrue(scope.closeIfEmpty());
    }

    @Test void replacedDirectoryIsNotTraversed() throws Exception {
        var scope = new RuntimeTempFiles(base);
        Path a = scope.create("cue-", ".wav");
        Files.delete(a);
        Files.createDirectory(a);
        Path child = Files.writeString(a.resolve("personal.txt"), "keep");
        assertThrows(IOException.class, () -> scope.release(a));
        assertFalse(scope.closeIfEmpty());
        assertEquals("keep", Files.readString(child));
        // The test owns its fixture and must not leave a live lease open.
        Files.delete(child);
        Files.delete(a);
        scope.release(a);
        assertTrue(scope.closeIfEmpty());
    }
}
