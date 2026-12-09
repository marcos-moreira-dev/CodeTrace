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
            Path project = root.resolve(name).getParent().getParent();
            for (String file : java.util.List.of("src/app.ts", "src/app.html", "src/app.css", "docs/DISENO.md", "package.json"))
                assertTrue(Files.isRegularFile(project.resolve(file)), file);
            assertTrue(PracticeEligibility.supports(project.resolve("src/app.ts")));
            assertTrue(PracticeEligibility.supports(project.resolve("src/app.html")));
            assertTrue(PracticeEligibility.supports(project.resolve("src/app.css")));
            assertFalse(PracticeEligibility.supports(project.resolve("docs/DISENO.md")));
            assertFalse(PracticeEligibility.supports(project.resolve("package.json")));
            assertFalse(Files.exists(project.resolve("app.ts")));
            assertTrue(Files.isDirectory(project.resolve("tests")));
            assertTrue(Files.isDirectory(project.resolve("resources")));
            assertTrue(Files.isRegularFile(project.resolve("docs/capturas/escritorio.png")));
            assertTrue(Files.readString(project.resolve("angular.json")).contains("\"src/main.ts\""));
            assertTrue(Files.readString(project.resolve("angular.json")).contains("\"input\": \"resources\""));
            assertTrue(Files.readString(project.resolve("tsconfig.json")).contains("\"src/main.ts\""));
            assertTrue(Files.readString(project.resolve("docs/BUILD_ORDER.md")).contains("`src/app.ts`"));
            assertFalse(Files.readString(project.resolve("docs/BUILD_ORDER.md")).contains("`src/vitest.config.ts`"));
            assertTrue(Files.readString(project.resolve("playwright.config.ts")).contains("testDir: 'tests'"));
            assertTrue(Files.readString(project.resolve("vitest.config.ts")).contains("tests/"));
        }
        var snapshot = ReferenceCatalogue.scan(root);
        assertTrue(snapshot.files().get("01-landing/src/app.html").typeable());
        assertTrue(snapshot.files().get("01-landing/src/app.css").typeable());
        assertTrue(snapshot.files().get("01-landing/src/app.ts").typeable());
        assertFalse(snapshot.files().get("01-landing/docs/DISENO.md").typeable());
        assertFalse(snapshot.files().get("01-landing/package.json").typeable());
        assertTrue(snapshot.files().get("01-landing/src/app.css").typeableUnits()
                > snapshot.files().get("01-landing/src/app.css").codeOnlyUnits());
        Path fx = library.open(BuiltInLibrary.JAVAFX);
        assertTrue(PracticeEligibility.supports(fx.resolve("01-inspector/resources/classic.css")));
        assertTrue(ReferenceCatalogue.scan(fx).files().get("01-inspector/resources/classic.css").typeable());
        assertTrue(PracticeEligibility.supports(temp.resolve("unrelated.html")));
        assertTrue(PracticeEligibility.supports("src/app.css"));
    }

    @Test
    void exportCompactAngularProjectsForCi() throws Exception {
        String folder = System.getProperty("codetrace.angularExport");
        org.junit.jupiter.api.Assumptions.assumeTrue(folder != null && !folder.isBlank());
        new BuiltInLibrary(Path.of(folder)).open(BuiltInLibrary.ANGULAR);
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
