package com.mmdev.codetrace.library;

import com.mmdev.codetrace.markdown.MarkdownRenderer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class StudyAssetIntegrityTest {
    @TempDir Path temp;

    @Test
    void teachingImagesResolveAndRenderWithoutNetwork() throws Exception {
        var library = new BuiltInLibrary(temp);
        int images = 0;
        var packs = new java.util.ArrayList<>(library.allPacks());
        packs.add(BuiltInLibrary.LEARNING_LABS);
        for (var pack : packs) {
            boolean labs = pack.equals(BuiltInLibrary.LEARNING_LABS) || library.studyPack(pack);
            List<String> entries = labs ? library.entries(pack) : library.guideEntries(pack);
            if (entries.isEmpty()) continue;
            Path root = library.open(pack);
            for (String name : entries) {
                if (!name.endsWith(".md")) continue;
                Path guide = root.resolve(name);
                String text = Files.readString(guide);
                if (!text.contains("![")) continue;
                var page = MarkdownRenderer.render(text, guide, root, false);
                assertEquals(0, page.unavailableImages(), name);
                assertEquals(0, page.externalImages(), name);
                assertTrue(page.localImages() > 0, name);
                images += page.localImages();
            }
        }
        assertTrue(images >= 55, "Expected illustrated guides and real screenshots: " + images);
    }

    @Test
    void packagedScreenshotsMatchOriginalWindowsCaptureHashes() throws Exception {
        var library = new BuiltInLibrary(temp);
        Path folder = library.open(BuiltInLibrary.LEARNING_LABS)
                .resolve("javaFX21/screenshots");
        List<String> sums = Files.readAllLines(folder.resolve("SHA256SUMS.txt"));
        assertEquals(8, sums.size());
        for (String sum : sums) {
            String[] pair = sum.split("\\s+", 2);
            Path image = folder.resolve(pair[1]);
            byte[] png = Files.readAllBytes(image);
            assertEquals((byte) 137, png[0], pair[1]);
            assertEquals(pair[0], HexFormat.of().formatHex(
                    MessageDigest.getInstance("SHA-256").digest(png)), pair[1]);
        }
    }
}
