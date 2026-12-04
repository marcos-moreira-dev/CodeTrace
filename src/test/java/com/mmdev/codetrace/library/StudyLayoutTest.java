package com.mmdev.codetrace.library;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class StudyLayoutTest {
    @TempDir Path temp;

    @Test
    void separateTechnologiesExposeShortPathsAndExplainConstructionOrder() throws Exception {
        var library = new BuiltInLibrary(temp);
        var packs = java.util.Map.of(BuiltInLibrary.JAVAFX, 8,
                BuiltInLibrary.POSTGRESQL, 10, BuiltInLibrary.SPRING_BOOT, 6);
        for (var item : packs.entrySet()) {
            var pack = item.getKey();
            assertTrue(library.allPacks().contains(pack));
            assertEquals(item.getValue().intValue(), library.projectCount(pack));
            Path root = library.open(pack);
            assertEquals("GUIA.md", library.entries(pack).getFirst());
            for (String name : library.entries(pack)) {
                assertTrue(Files.isRegularFile(root.resolve(name)), name);
                assertFalse(name.contains("/src/"), name);
                if (name.endsWith("/BUILD_ORDER.md"))
                    assertTrue(Files.readString(root.resolve(name)).contains("orden de construcción"), name);
            }
        }
        Path fx = library.open(BuiltInLibrary.JAVAFX);
        Path old = library.open(BuiltInLibrary.LEARNING_LABS);
        assertArrayEquals(Files.readAllBytes(old.resolve("javaFX21/src/main/java/labs/inspector/InspectorApp.java")),
                Files.readAllBytes(fx.resolve("01-inspector/InspectorApp.java")));
        assertArrayEquals(Files.readAllBytes(old.resolve("javaFX21/screenshots/01-inspector.png")),
                Files.readAllBytes(fx.resolve("01-inspector/resultado.png")));
        Path java = library.open(library.packs().getFirst());
        assertTrue(Files.readString(java.resolve("02-estructuras-datos/arbol-avl/BUILD_ORDER.md"))
                .contains("reconstruir el programa desde cero"));
        assertTrue(Files.isRegularFile(library.open(BuiltInLibrary.SPRING_BOOT)
                .resolve("06-modular-monolith/inventory/Inventory.java")));
    }

    @Test
    void exportActualMaterializedFoldersForOptionalCiExecution() throws Exception {
        String folder = System.getProperty("codetrace.studyExport");
        org.junit.jupiter.api.Assumptions.assumeTrue(folder != null && !folder.isBlank());
        var library = new BuiltInLibrary(Path.of(folder));
        library.open(BuiltInLibrary.JAVAFX);
        library.open(BuiltInLibrary.POSTGRESQL);
        library.open(BuiltInLibrary.SPRING_BOOT);
    }
}
