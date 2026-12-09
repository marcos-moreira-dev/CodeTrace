package com.mmdev.codetrace.library;

import com.mmdev.codetrace.reference.PracticeEligibility;
import com.mmdev.codetrace.reference.ReferenceCatalogue;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class AngularLibraryTest {
    @TempDir Path temp;

    @Test
    void materializesAllSixteenIndependentProjectsAndPreservesOtherPacks() throws Exception {
        var library = new BuiltInLibrary(temp.resolve("v19"));
        var pack = BuiltInLibrary.ANGULAR;
        assertTrue(library.allPacks().contains(pack));
        assertEquals(19, library.allPacks().size());
        assertEquals(16, library.projectCount(pack));
        assertEquals(1037, library.packs().stream().mapToInt(library::size).sum());
        Path root = library.open(pack);
        assertEquals("GUIA.md", library.entries(pack).getFirst());
        for (String name : library.entries(pack))
            assertTrue(Files.isRegularFile(root.resolve(name)), name);
        for (String name : library.entries(pack)) {
            if (!name.endsWith("/BUILD_ORDER.md")) continue;
            Path project = root.resolve(name).getParent();
            for (String file : java.util.List.of("app.ts", "app.html", "app.css", "DISENO.md", "package.json"))
                assertTrue(Files.isRegularFile(project.resolve(file)), file);
            assertTrue(PracticeEligibility.supports(project.resolve("app.ts")));
            assertTrue(PracticeEligibility.supports(project.resolve("app.html")));
            assertTrue(PracticeEligibility.supports(project.resolve("app.css")));
            assertFalse(PracticeEligibility.supports(project.resolve("DISENO.md")));
            assertFalse(PracticeEligibility.supports(project.resolve("package.json")));
        }
        var snapshot = ReferenceCatalogue.scan(root);
        assertTrue(snapshot.files().get("01-landing/app.html").typeable());
        assertTrue(snapshot.files().get("01-landing/app.css").typeable());
        assertTrue(snapshot.files().get("01-landing/app.ts").typeable());
        assertFalse(snapshot.files().get("01-landing/DISENO.md").typeable());
        assertFalse(snapshot.files().get("01-landing/package.json").typeable());
        assertTrue(snapshot.files().get("01-landing/app.css").typeableUnits()
                > snapshot.files().get("01-landing/app.css").codeOnlyUnits());
        Path fx = library.open(BuiltInLibrary.JAVAFX);
        assertTrue(PracticeEligibility.supports(fx.resolve("01-inspector/resources/classic.css")));
        assertTrue(ReferenceCatalogue.scan(fx).files().get("01-inspector/resources/classic.css").typeable());
        assertTrue(PracticeEligibility.supports(temp.resolve("unrelated.html")));
        assertTrue(PracticeEligibility.supports("app.css"));
    }

    @Test
    void openingAngularDoesNotReplaceThePreviousCache() throws Exception {
        Path previous = temp.resolve("v18/javafx21/01-inspector/InspectorApp.java");
        Files.createDirectories(previous.getParent());
        Files.writeString(previous, "old reference");
        new BuiltInLibrary(temp.resolve("v19")).open(BuiltInLibrary.ANGULAR);
        assertEquals("old reference", Files.readString(previous));
    }
}
