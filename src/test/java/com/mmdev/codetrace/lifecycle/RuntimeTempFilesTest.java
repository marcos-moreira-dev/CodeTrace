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
        // Read the contents after releasing the lock: Windows may enforce
        // mandatory locking on the journal during the lifetime of the scope.
        try (FileChannel competitor = FileChannel.open(journal,
                StandardOpenOption.READ, StandardOpenOption.WRITE)) {
            assertThrows(OverlappingFileLockException.class, competitor::tryLock);
        }
        scope.release(file);
        assertTrue(Files.exists(journal));
        assertTrue(scope.closeIfEmpty());
        assertFalse(Files.exists(journal));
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
