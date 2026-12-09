package com.mmdev.codetrace.library;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class JavaIntegratedGuidesTest {
    @TempDir Path temp;

    @Test
    void coversIntegratedCollectionAndPreservesSources() throws Exception {
        var library = new BuiltInLibrary(temp);
        var pack = library.packs().stream()
                .filter(p -> p.id().equals("java21")).findFirst().orElseThrow();
        Path root = library.open(pack);
        var directories = new HashSet<Path>();
        int sources = 0;
        for (String name : library.entries(pack)) {
            if (!name.startsWith("05-patrones-diseno-counter-strike/")) continue;
            Path source = root.resolve(name);
            Path guide = root.resolve(name.replace(PracticeProjectLayout.TRACK + "src/",
                    PracticeProjectLayout.TRACK + "docs/")).getParent().resolve("BUILD_ORDER.md");
            assertTrue(Files.isRegularFile(guide), guide.toString());
            assertTrue(Files.readString(guide).contains(source.getFileName().toString()), name);
            directories.add(source.getParent());
            sources++;
        }
        assertEquals(79, sources);
        assertEquals(16, directories.size());
        assertEquals(244, library.size(pack));
    }
}
