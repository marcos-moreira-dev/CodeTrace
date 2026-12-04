package com.mmdev.codetrace.library;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class JavaAlgorithmGuidesTest {
    @TempDir Path temp;

    @Test
    void coversEveryAlgorithmSourceWithoutChangingCatalog() throws Exception {
        var library = new BuiltInLibrary(temp);
        var pack = library.packs().stream().filter(p -> p.id().equals("java21")).findFirst().orElseThrow();
        Path root = library.open(pack);
        var directories = new HashSet<Path>();
        int sources = 0;
        for (String source : library.entries(pack)) {
            if (!source.startsWith("03-algoritmos/")) continue;
            Path file = root.resolve(source);
            Path guide = file.getParent().resolve("BUILD_ORDER.md");
            assertTrue(Files.isRegularFile(guide), guide.toString());
            assertTrue(Files.readString(guide).contains(file.getFileName().toString()), source);
            directories.add(file.getParent());
            sources++;
        }
        assertEquals(34, sources);
        assertEquals(19, directories.size());
        assertEquals(244, library.size(pack));
        assertTrue(Files.isRegularFile(root.resolve("03-algoritmos/dijkstra/algoritmo.svg")));
    }
}
