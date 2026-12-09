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
                if (pack.equals(BuiltInLibrary.JAVAFX) && name.contains("/")) {
                    String relative = name.substring(name.indexOf('/') + 1);
                    if (relative.endsWith(".java")) assertTrue(relative.startsWith("src/"), name);
                    if (relative.endsWith(".md") || relative.endsWith(".png") || relative.endsWith(".svg"))
                        assertTrue(relative.startsWith("docs/"), name);
                    if (relative.endsWith(".css")) assertTrue(relative.startsWith("resources/"), name);
                } else if (pack.equals(BuiltInLibrary.SPRING_BOOT) && name.contains("/")) {
                    String relative = name.substring(name.indexOf('/') + 1);
                    if (relative.endsWith(".java"))
                        assertTrue(relative.startsWith("src/") || relative.startsWith("tests/"), name);
                    if (relative.endsWith(".md") || relative.endsWith(".svg"))
                        assertTrue(relative.startsWith("docs/"), name);
                } else if (pack.equals(BuiltInLibrary.POSTGRESQL) && name.startsWith("01-modelo/")) {
                    if (name.endsWith(".sql")) assertTrue(name.startsWith("01-modelo/src/"), name);
                    else assertTrue(name.startsWith("01-modelo/docs/"), name);
                } else {
                    assertFalse(name.contains("/src/"), name);
                }
                if (name.endsWith("/BUILD_ORDER.md"))
                    assertTrue(Files.readString(root.resolve(name)).contains("orden de construcción"), name);
            }
        }
        Path fx = library.open(BuiltInLibrary.JAVAFX);
        Path old = library.open(BuiltInLibrary.LEARNING_LABS);
        assertArrayEquals(Files.readAllBytes(old.resolve("javaFX21/src/main/java/labs/inspector/InspectorApp.java")),
                Files.readAllBytes(fx.resolve("01-inspector/src/InspectorApp.java")));
        assertArrayEquals(Files.readAllBytes(old.resolve("javaFX21/screenshots/01-inspector.png")),
                Files.readAllBytes(fx.resolve("01-inspector/docs/resultado.png")));
        assertFalse(Files.exists(fx.resolve("02-workspace/WorkspaceApp.java")));
        assertTrue(Files.isRegularFile(fx.resolve("02-workspace/src/WorkspaceApp.java")));
        assertTrue(Files.isRegularFile(fx.resolve("02-workspace/resources/classic.css")));
        assertTrue(Files.isRegularFile(fx.resolve("02-workspace/pom.xml")));
        String workspaceGuide = Files.readString(fx.resolve("02-workspace/docs/BUILD_ORDER.md"));
        assertTrue(workspaceGuide.contains("`src/WorkspaceApp.java`"));
        assertTrue(workspaceGuide.contains("resources/classic.css"));
        assertTrue(workspaceGuide.contains("src/_soporte/PreviewCapture.java"));
        assertTrue(Files.isRegularFile(fx.resolve("01-inspector/demo-files/notes.txt")));
        Path java = library.open(library.packs().getFirst());
        assertTrue(Files.readString(java.resolve("02-estructuras-datos/arbol-avl/BUILD_ORDER.md"))
                .contains("reconstruir el programa desde cero"));
        Path sql = library.open(BuiltInLibrary.POSTGRESQL);
        assertTrue(Files.isRegularFile(sql.resolve("01-modelo/src/01_schema.sql")));
        assertTrue(Files.isRegularFile(sql.resolve("01-modelo/docs/EXPECTED.md")));
        assertTrue(Files.isRegularFile(sql.resolve("06-joins/exercise.sql")));
        String sqlGuide = Files.readString(sql.resolve("01-modelo/docs/BUILD_ORDER.md"));
        assertTrue(sqlGuide.contains("`src/01_schema.sql`"));
        assertTrue(sqlGuide.contains("](../src/01_schema.sql)"));
        assertTrue(sqlGuide.contains("](../../06-joins/BUILD_ORDER.md)"));
        assertTrue(Files.readString(sql.resolve("06-joins/BUILD_ORDER.md"))
                .contains("../01-modelo/src/01_schema.sql"));
        Path spring = library.open(BuiltInLibrary.SPRING_BOOT);
        assertTrue(Files.isRegularFile(spring.resolve("06-modular-monolith/src/inventory/Inventory.java")));
        assertTrue(Files.isRegularFile(spring.resolve("06-modular-monolith/tests/ShopTest.java")));
        String springGuide = Files.readString(spring.resolve("06-modular-monolith/docs/BUILD_ORDER.md"));
        assertTrue(springGuide.contains("`src/inventory/Inventory.java`"));
        assertTrue(springGuide.contains("`tests/ShopTest.java`"));
        assertFalse(Files.exists(spring.resolve("06-modular-monolith/inventory/Inventory.java")));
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
