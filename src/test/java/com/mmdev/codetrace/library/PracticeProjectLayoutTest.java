package com.mmdev.codetrace.library;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class PracticeProjectLayoutTest {
    @TempDir Path temp;
    private static final Map<String, Integer> COUNTS = Map.of(
            "java21", 79, "typescript", 33, "python", 33, "cpp", 35, "csharp", 18);

    @Test
    void everyIntegratedSourceIsPreservedAndSeparatedFromItsGuides() throws Exception {
        var library = new BuiltInLibrary(temp);
        String track = PracticeProjectLayout.TRACK;
        for (var pack : library.packs()) {
            Path root = library.open(pack);
            var sources = library.entries(pack).stream().filter(p -> p.startsWith(track)).toList();
            assertEquals(COUNTS.getOrDefault(pack.id(), 0).intValue(), sources.size());
            for (String name : sources) {
                assertTrue(name.startsWith(track + "src/"), name);
                String original = track + name.substring((track + "src/").length());
                try (var input = BuiltInLibrary.class.getResourceAsStream("/practice/" + pack.id() + "/" + original)) {
                    assertNotNull(input, original);
                    assertArrayEquals(input.readAllBytes(), Files.readAllBytes(root.resolve(name)), name);
                }
                assertFalse(Files.exists(root.resolve(original)), original);
            }
            for (String guide : library.guideEntries(pack)) {
                if (!guide.startsWith(track)) continue;
                assertTrue(guide.startsWith(track + "docs/"), guide);
                if (guide.endsWith("/BUILD_ORDER.md")) {
                    String content = Files.readString(root.resolve(guide));
                    assertTrue(content.contains("Organización del proyecto de estudio"), guide);
                    String local = guide.substring((track + "docs/").length());
                    String folder = local.equals("BUILD_ORDER.md") ? "src/"
                            : "src/" + local.substring(0, local.lastIndexOf('/') + 1);
                    assertTrue(content.contains("desde " + folder), guide);
                    assertTrue(Files.isDirectory(root.resolve(track + folder)), guide);
                }
            }
        }
        assertTrue(Files.isRegularFile(library.open(library.packs().getFirst())
                .resolve("01-fundamentos/sintaxis/Tipos.java")));
    }

    @Test
    void exportIntegratedProjectsForCi() throws Exception {
        String folder = System.getProperty("codetrace.practiceExport");
        org.junit.jupiter.api.Assumptions.assumeTrue(folder != null && !folder.isBlank());
        var library = new BuiltInLibrary(Path.of(folder));
        for (var pack : library.packs())
            if (COUNTS.containsKey(pack.id())) library.open(pack);
    }
}
