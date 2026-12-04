package com.mmdev.codetrace.library;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class JavaPracticeGuidesTest {
    @TempDir Path temp;

    @Test
    void guidesDoNotChangeSourceCountsAndCoverGeneralPatterns() throws Exception {
        var library = new BuiltInLibrary(temp);
        var java = library.packs().stream().filter(p -> p.id().equals("java21")).findFirst().orElseThrow();
        assertEquals(244, library.size(java));
        Path root = library.open(java);
        var directories = new HashSet<Path>();
        for (String source : library.entries(java)) {
            if (!source.startsWith("04-patrones-diseno/")) continue;
            Path path = root.resolve(source);
            Path guide = path.getParent().resolve("BUILD_ORDER.md");
            assertTrue(Files.isRegularFile(guide), guide.toString());
            assertTrue(Files.readString(guide).contains(path.getFileName().toString()), source);
            directories.add(path.getParent());
        }
        assertEquals(14, directories.size());
        assertTrue(Files.isRegularFile(root.resolve("04-patrones-diseno/adapter/flujo.svg")));
    }
}
