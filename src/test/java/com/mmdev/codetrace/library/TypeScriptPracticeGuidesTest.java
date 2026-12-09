package com.mmdev.codetrace.library;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class TypeScriptPracticeGuidesTest {
    @TempDir Path temp;

    @Test
    void installsAllTypeScriptGuidesWithoutChangingSourceCatalog() throws Exception {
        var library = new BuiltInLibrary(temp);
        var pack = library.packs().stream().filter(p -> p.id().equals("typescript")).findFirst().orElseThrow();
        Path root = library.open(pack);
        var directories = new HashSet<Path>();
        for (String source : library.entries(pack)) {
            Path path = root.resolve(source);
            Path guide = root.resolve(source.replace(PracticeProjectLayout.TRACK + "src/",
                    PracticeProjectLayout.TRACK + "docs/")).getParent().resolve("BUILD_ORDER.md");
            assertTrue(Files.isRegularFile(guide), guide.toString());
            assertTrue(Files.readString(guide).contains(path.getFileName().toString()), source);
            directories.add(path.getParent());
        }
        assertEquals(125, library.size(pack));
        assertEquals(69, directories.size());
        assertTrue(Files.isRegularFile(root.resolve("01-fundamentos/discriminated-unions/narrowing.svg")));
        assertEquals(1037, library.packs().stream().mapToInt(library::size).sum());
    }
}
