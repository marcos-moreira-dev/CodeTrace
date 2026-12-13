package com.mmdev.codetrace.library;

import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class LibraryRetirementPlanTest {
    @TempDir Path temp;

    @Test void knownReferencesAndUnknownHistoryPreventAutomaticRetirement() throws Exception {
        Path root = temp.toRealPath();
        Path old = Files.createDirectories(root.resolve("v1/java21"));
        Path current = Files.createDirectories(root.resolve(BuiltInLibrary.CATALOG_VERSION));
        Path other = Files.createDirectory(root.resolve("v40"));
        Path personal = Files.writeString(old.resolve("saved.ctrace"), "personal");
        Files.writeString(current.resolve("source.java"), "1234");
        Files.writeString(other.resolve("old.java"), "12");
        Files.createDirectory(root.resolve("custom"));
        var report = LibraryRetirementPlan.inspect(root, List.of(old), old::equals);
        var rows = report.rows().stream().collect(java.util.stream.Collectors.toMap(
                LibraryRetirementPlan.Row::version, row -> row));
        var r = rows.get("v1");
        assertEquals(8, r.observedBytes());
        assertTrue(r.reasons().contains(LibraryRetirementPlan.Reason.KNOWN_REFERENCE));
        assertTrue(r.reasons().contains(LibraryRetirementPlan.Reason.STORED_CONFIGURATION));
        assertTrue(r.reasons().contains(LibraryRetirementPlan.Reason.PERSONAL_SESSION_PRESENT));
        assertTrue(rows.get("v40").reasons().contains(
                LibraryRetirementPlan.Reason.HISTORICAL_DEPENDENCIES_UNKNOWN));
        assertTrue(rows.get(BuiltInLibrary.CATALOG_VERSION).reasons().contains(
                LibraryRetirementPlan.Reason.CURRENT_CATALOG));
        assertFalse(rows.get("custom").sizeComplete());
        assertEquals(14, report.observedBytes());
        assertEquals(0, report.automaticallyReclaimableBytes());
        assertEquals("personal", Files.readString(personal));
        assertTrue(report.describe().contains("0 MiB"));
    }

    @Test void missingRootIsNotCreatedAndLinksAreNotFollowed() throws Exception {
        Path base = temp.toRealPath();
        Path missing = base.resolve("missing");
        assertTrue(LibraryRetirementPlan.inspect(missing, List.of(), p -> false).rows().isEmpty());
        assertFalse(Files.exists(missing));
        Path root = Files.createDirectory(base.resolve("library"));
        Path old = Files.createDirectory(root.resolve("v2"));
        Path outside = Files.createDirectory(base.resolve("outside"));
        Path sentinel = Files.writeString(outside.resolve("personal.txt"), "keep");
        try {
            Files.createSymbolicLink(old.resolve("linked"), outside);
        } catch (UnsupportedOperationException | java.io.IOException | SecurityException unavailable) {
            org.junit.jupiter.api.Assumptions.assumeTrue(false, "Symlinks unavailable");
        }
        var report = LibraryRetirementPlan.inspect(root, List.of(), p -> false);
        assertEquals(0, report.observedBytes());
        assertFalse(report.sizeComplete());
        assertEquals("keep", Files.readString(sentinel));
    }
}
