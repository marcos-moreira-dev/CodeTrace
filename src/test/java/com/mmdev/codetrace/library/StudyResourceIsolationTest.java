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
        for (var pack : library.packs()) {
            if (!pack.equals(javaPack) && !pack.equals(tsPack)) {
                assertTrue(library.guideEntries(pack).isEmpty());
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
        assertTrue(current.startsWith(base.resolve("v21")));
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
        assertTrue(current.startsWith(base.resolve("v21")));
        assertTrue(Files.readString(current.resolve("01-modelo/03_queries.sql")).contains("COALESCE"));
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
