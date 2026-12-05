package com.mmdev.codetrace.library;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class LearningLabsTest {
    @TempDir Path temp;

    @Test
    void separateOfflineCollectionPreservesOriginalCatalog() throws Exception {
        var library = new BuiltInLibrary(temp);
        assertEquals(14, library.packs().size());
        assertEquals(19, library.allPacks().size());
        assertFalse(library.allPacks().contains(BuiltInLibrary.LEARNING_LABS));
        assertEquals(1037, library.packs().stream().mapToInt(library::size).sum());
        var labs = BuiltInLibrary.LEARNING_LABS;
        Path root = library.open(labs);
        assertEquals("README.md", library.entries(labs).getFirst());
        for (String file : library.entries(labs)) {
            assertTrue(Files.isRegularFile(root.resolve(file)), file);
            assertTrue(Files.size(root.resolve(file)) > 0, file);
        }
        assertTrue(Files.isRegularFile(root.resolve("postgresql18/03_queries.sql")));
        assertTrue(Files.isRegularFile(root.resolve("javaFX21/pom.xml")));
        assertTrue(Files.isRegularFile(root.resolve("spring-boot4/pom.xml")));
        Path guide = root.resolve("javaFX21/src/main/java/labs/workspace/BUILD_ORDER.md");
        assertTrue(Files.isRegularFile(guide.getParent().resolve("../../../../../../diagramas/workspace-anatomia.svg").normalize()));
    }
}
