package com.mmdev.codetrace.library;

import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ProfileDataArchiveTest {
    @TempDir Path temp;
    @Test void backupAndRestoreExactLibraryPathWithoutOverwrite() throws Exception {
        Path base = temp.toRealPath();
        Path profile = base.resolve(".codetrace");
        Path source = Files.createDirectories(profile.resolve("practice-library/v1/java21"));
        Path original = Files.writeString(source.resolve("Example.java"), "modified");
        Files.createDirectory(source.resolve("empty"));
        Path sentinel = Files.writeString(base.resolve("personal.ctrace"), "keep");
        var service = new ProfileDataArchive(profile);
        Path version = source.getParent();
        Path backup = service.backup(version, base);
        assertEquals("modified", Files.readString(original));
        Files.delete(original); // fixture only
        assertEquals(version, service.restore(backup));
        assertEquals("modified", Files.readString(original));
        assertTrue(Files.isDirectory(source.resolve("empty")));
        Files.writeString(original, "new");
        assertThrows(java.io.IOException.class, () -> service.restore(backup));
        assertEquals("new", Files.readString(original));
        assertEquals("keep", Files.readString(sentinel));
        assertThrows(java.io.IOException.class, () -> service.backup(version, profile));
    }
    @Test void historicalRetirementPreservesOriginalTreeAndAllowsExactPathRecovery() throws Exception {
        Path base = temp.toRealPath();
        Path profile = base.resolve(".codetrace");
        Path version = Files.createDirectories(profile.resolve("practice-library/v1"));
        Path file = Files.writeString(version.resolve("custom.java"), "personal edit");
        Path sentinel = Files.writeString(base.resolve("outside.ctrace"), "keep");
        var service = new ProfileDataArchive(profile);
        Path retirement = service.retireHistorical(version, base);
        assertFalse(Files.exists(version));
        assertEquals("personal edit", Files.readString(retirement.resolve("payload/custom.java")));
        assertEquals(version, service.restore(retirement));
        assertEquals("personal edit", Files.readString(file));
        assertEquals("keep", Files.readString(sentinel));
        assertTrue(Files.exists(retirement.resolve("payload")));
    }

    @Test void currentCatalogAndEmbeddedSessionsCannotBeRetired() throws Exception {
        Path base = temp.toRealPath();
        Path profile = base.resolve(".codetrace");
        Path current = Files.createDirectories(profile.resolve("practice-library/" + BuiltInLibrary.CATALOG_VERSION));
        Path historical = Files.createDirectories(profile.resolve("practice-library/v1"));
        Path session = Files.writeString(historical.resolve("my.ctrace"), "personal");
        var service = new ProfileDataArchive(profile);
        assertThrows(java.io.IOException.class, () -> service.retireHistorical(current, base));
        assertThrows(java.io.IOException.class, () -> service.retireHistorical(historical, base));
        assertEquals("personal", Files.readString(session));
    }

    @Test
    @org.junit.jupiter.api.condition.EnabledOnOs(org.junit.jupiter.api.condition.OS.WINDOWS)
    void windowsJunctionDoesNotGrantAuthorityOverExternalDirectory() throws Exception {
        Path base = temp.toRealPath();
        Path profile = base.resolve(".codetrace");
        Path source = Files.createDirectories(profile.resolve("practice-library/v1"));
        Path outside = Files.createDirectory(base.resolve("proyecto externo"));
        Path sentinel = Files.writeString(outside.resolve("personal.ctrace"), "keep");
        Path junction = source.resolve("junction");
        // cmd.exe fixture only; neither production code nor cleanup follows the link.
        Process create = new ProcessBuilder("cmd.exe", "/d", "/c", "mklink", "/J",
                junction.toString(), outside.toString()).redirectErrorStream(true).start();
        assertTrue(create.waitFor(20, java.util.concurrent.TimeUnit.SECONDS));
        assertEquals(0, create.exitValue(), new String(create.getInputStream().readAllBytes()));
        try {
            var service = new ProfileDataArchive(profile);
            assertThrows(java.io.IOException.class, () -> service.backup(source, base));
            assertThrows(java.io.IOException.class, () -> service.retireHistorical(source, base));
            assertEquals("keep", Files.readString(sentinel));
        } finally {
            // rmdir without /S removes only the exact fixture junction.
            Process remove = new ProcessBuilder("cmd.exe", "/d", "/c", "rmdir",
                    junction.toString()).redirectErrorStream(true).start();
            assertTrue(remove.waitFor(20, java.util.concurrent.TimeUnit.SECONDS));
            assertEquals(0, remove.exitValue());
        }
        assertEquals("keep", Files.readString(sentinel));
    }

    @Test void tamperedArchiveAndUnknownScopeCannotRestore() throws Exception {
        Path base = temp.toRealPath();
        Path profile = base.resolve(".codetrace");
        Path commands = Files.createDirectories(profile.resolve("commands"));
        Path file = Files.writeString(commands.resolve("preset.ctcmd"), "original");
        var service = new ProfileDataArchive(profile);
        Path backup = service.backup(commands, base);
        Files.writeString(backup.resolve("payload/preset.ctcmd"), "tampered");
        Files.delete(file); // fixture only
        assertThrows(java.io.IOException.class, () -> service.restore(backup));
        assertFalse(Files.exists(file));
        assertThrows(java.io.IOException.class, () -> service.backup(profile, base));
    }
}
