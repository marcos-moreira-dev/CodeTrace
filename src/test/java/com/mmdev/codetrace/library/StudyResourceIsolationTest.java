package com.mmdev.codetrace.library;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class StudyResourceIsolationTest {
    @TempDir Path temp;

    @Test
    void sourceCountsAndGuideCountsAreIndependent() throws Exception {
        var library = new BuiltInLibrary(temp);
        var javaPack = library.packs().stream().filter(p -> p.id().equals("java21")).findFirst().orElseThrow();
        var tsPack = library.packs().stream().filter(p -> p.id().equals("typescript")).findFirst().orElseThrow();
        assertEquals(244, library.size(javaPack));
        assertEquals(86, library.guideCount(javaPack));
        assertEquals(125, library.size(tsPack));
        assertEquals(69, library.guideCount(tsPack));
        var expectedCounts = java.util.Map.ofEntries(
                java.util.Map.entry("java21", 86), java.util.Map.entry("typescript", 69),
                java.util.Map.entry("c", 3), java.util.Map.entry("go", 1),
                java.util.Map.entry("powershell", 1), java.util.Map.entry("shell", 1),
                java.util.Map.entry("cmd", 1), java.util.Map.entry("python", 36),
                java.util.Map.entry("kotlin", 32), java.util.Map.entry("javascript", 27),
                java.util.Map.entry("ruby", 30), java.util.Map.entry("csharp", 34), java.util.Map.entry("cpp", 30));
        assertEquals(1037, library.packs().stream().mapToInt(library::size).sum());
        for (var pack : library.packs()) {
            assertEquals(expectedCounts.getOrDefault(pack.id(), 0).intValue(),
                    library.guideCount(pack), pack.id());
            Path root = library.open(pack);
            for (String guide : library.guideEntries(pack)) {
                Path file = root.resolve(guide);
                assertTrue(Files.isRegularFile(file), guide);
                assertFalse(library.entries(pack).contains(guide), guide);
                if (guide.endsWith("/BUILD_ORDER.md")) {
                    assertFalse(com.mmdev.codetrace.reference.PracticeEligibility.supports(file), guide);
                    String content = Files.readString(file);
                    assertTrue(content.contains("Bottom-up") && content.contains("Top-down"), guide);
                }
            }
        }
    }

    @Test
    void openingNewCatalogueDoesNotRewriteLegacyReferences() throws Exception {
        Path base = temp.resolve("practice-library");
        Path legacy = base.resolve("v15/java21/01-fundamentos/sintaxis/Tipos.java");
        Files.createDirectories(legacy.getParent());
        Files.writeString(legacy, "legacy reference with existing session fingerprint");
        var typing = new com.mmdev.codetrace.practice.TypingSession(Files.readString(legacy));
        typing.type("legacy");
        var virtual = new com.mmdev.codetrace.workspace.VirtualWorkspace();
        String relative = "01-fundamentos/sintaxis/Tipos.java";
        virtual.ensureFile(relative);
        virtual.setText(relative, typing.enteredText());
        Path legacyRoot = base.resolve("v15/java21");
        String fingerprint = com.mmdev.codetrace.reference.ReferenceFingerprint.sha256(legacy);
        Path archive = temp.resolve("previous.ctrace");
        com.mmdev.codetrace.progress.SessionArchive.save(archive,
                new com.mmdev.codetrace.progress.SessionArchive.State(
                        legacyRoot, virtual, java.util.Map.of(relative, typing),
                        java.util.Map.of(relative, fingerprint)));
        var library = new BuiltInLibrary(base.resolve(BuiltInLibrary.CATALOG_VERSION));
        Path current = library.open(library.packs().getFirst());
        assertTrue(current.startsWith(base.resolve("v25")));
        assertEquals("legacy reference with existing session fingerprint", Files.readString(legacy));
        assertTrue(Files.isRegularFile(current.resolve("01-fundamentos/sintaxis/Tipos.java")));
        var restored = com.mmdev.codetrace.progress.SessionArchive.load(archive);
        assertEquals(legacyRoot, restored.referenceRoot());
        assertEquals(fingerprint, restored.referenceHashes().get(relative));
        assertEquals(6, restored.sessions().get(relative).correctCount());
        assertEquals("legacy", restored.workspace().text(relative));
        assertEquals(fingerprint, com.mmdev.codetrace.reference.ReferenceFingerprint.sha256(legacy));
    }

    @Test
    void commentedStudySourcesPreservePreviousStudyCache() throws Exception {
        Path base = temp.resolve("practice-library");
        Path old = base.resolve("v17/postgresql18/01-modelo/03_queries.sql");
        Files.createDirectories(old.getParent());
        Files.writeString(old, "SELECT 1;");
        var library = new BuiltInLibrary(base.resolve(BuiltInLibrary.CATALOG_VERSION));
        Path current = library.open(BuiltInLibrary.POSTGRESQL);
        assertTrue(current.startsWith(base.resolve("v25")));
        assertTrue(Files.readString(current.resolve("01-modelo/src/03_queries.sql")).contains("COALESCE"));
        assertEquals("SELECT 1;", Files.readString(old));
    }

    @Test
    void refusesSymlinkInExtractionInsteadOfWritingOutside() throws Exception {
        var library = new BuiltInLibrary(temp.resolve("cache"));
        var pack = library.packs().getFirst();
        Path folder = library.open(pack);
        Path target = folder.resolve(library.entries(pack).getFirst());
        Path outside = Files.writeString(temp.resolve("outside.txt"), "keep me");
        Files.delete(target);
        try {
            Files.createSymbolicLink(target, outside);
        } catch (UnsupportedOperationException | java.io.IOException | SecurityException ex) {
            assumeTrue(false, "Symbolic links unavailable in this environment");
        }
        assertThrows(java.io.IOException.class, () -> library.open(pack));
        assertEquals("keep me", Files.readString(outside));
    }
}
