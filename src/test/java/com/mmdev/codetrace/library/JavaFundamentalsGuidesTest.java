package com.mmdev.codetrace.library;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class JavaFundamentalsGuidesTest {
    @TempDir Path temp;

    @Test
    void coversAllFundamentalsWithoutChangingSourceCounts() throws Exception {
        var library = new BuiltInLibrary(temp);
        var pack = library.packs().stream()
                .filter(p -> p.id().equals("java21")).findFirst().orElseThrow();
        Path root = library.open(pack);
        var directories = new HashSet<Path>();
        int sources = 0;
        for (String name : library.entries(pack)) {
            if (!name.startsWith("01-fundamentos/")) continue;
            Path source = root.resolve(name);
            Path guide = source.getParent().resolve("BUILD_ORDER.md");
            assertTrue(Files.isRegularFile(guide), guide.toString());
            assertTrue(Files.readString(guide).contains(source.getFileName().toString()), name);
            directories.add(source.getParent());
            sources++;
        }
        assertEquals(28, sources);
        assertEquals(15, directories.size());
        assertEquals(244, library.size(pack));
        assertTrue(Files.isRegularFile(root.resolve("01-fundamentos/funciones/callback.svg")));
    }
}
