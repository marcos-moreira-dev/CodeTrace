package com.mmdev.codetrace.library;

import com.mmdev.codetrace.markdown.MarkdownRenderer;
import com.mmdev.codetrace.reference.PracticeEligibility;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class DomainStudyTest {
    @TempDir Path temp;

    @Test
    void everyVisualArchetypeHasConceptualGuideAndLocalResult() throws Exception {
        var library = new BuiltInLibrary(temp.resolve("v21"));
        for (var pack : java.util.List.of(BuiltInLibrary.JAVAFX, BuiltInLibrary.ANGULAR)) {
            Path root = library.open(pack);
            var guides = library.entries(pack).stream().filter(n -> n.endsWith("/DOMINIO.md")).toList();
            assertEquals(library.projectCount(pack), guides.size());
            for (String name : guides) {
                Path guide = root.resolve(name);
                String content = Files.readString(guide);
                assertTrue(content.contains("Conceptos y flujo"), name);
                assertTrue(content.contains("Reglas del dominio"), name);
                assertFalse(PracticeEligibility.supports(guide), name);
                var page = MarkdownRenderer.render(content, guide, root, false);
                assertTrue(page.localImages() >= 1, name);
                assertEquals(0, page.unavailableImages(), name);
                assertEquals(0, page.externalImages(), name);
            }
        }
        Path invoice = library.open(BuiltInLibrary.FACTURADOR);
        Path gallery = invoice.resolve("RESULTADOS.md");
        var result = MarkdownRenderer.render(Files.readString(gallery), gallery, invoice, false);
        assertEquals(20, result.localImages());
        assertEquals(0, result.unavailableImages());
        assertFalse(PracticeEligibility.supports(gallery));
    }

    @Test
    void oldStudyCacheRemainsUntouched() throws Exception {
        Path old = temp.resolve("v20/angular22/01-landing/app.css");
        Files.createDirectories(old.getParent());
        Files.writeString(old, "old CSS reference");
        var library = new BuiltInLibrary(temp.resolve(BuiltInLibrary.CATALOG_VERSION));
        library.open(BuiltInLibrary.ANGULAR);
        assertEquals("old CSS reference", Files.readString(old));
    }
}
