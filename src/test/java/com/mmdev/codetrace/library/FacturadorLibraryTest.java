package com.mmdev.codetrace.library;

import com.mmdev.codetrace.reference.PracticeEligibility;
import com.mmdev.codetrace.reference.ReferenceCatalogue;
import java.nio.file.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class FacturadorLibraryTest {
    @TempDir Path temp;

    @Test void opensOneIntegratedProjectWithoutChangingOtherCollections() throws Exception {
        var library = new BuiltInLibrary(temp.resolve("v20"));
        var pack = BuiltInLibrary.FACTURADOR;
        assertEquals(19, library.allPacks().size());
        assertEquals(1, library.projectCount(pack));
        assertEquals(16, library.projectCount(BuiltInLibrary.ANGULAR));
        Path root = library.open(pack);
        assertEquals("GUIA.md", library.entries(pack).getFirst());
        assertTrue(library.entries(pack).size() >= 150);
        for (String name : library.entries(pack))
            assertTrue(Files.isRegularFile(root.resolve(name)), name);
        var index = ReferenceCatalogue.scan(root);
        for (String name : java.util.List.of("01-postgresql/01_schema.sql",
                "02-spring-boot/src/main/java/com/mmdev/facturador/dominio/CalculadoraFactura.java",
                "03-angular/app.ts", "03-angular/app.html", "03-angular/app.css",
                "06-pruebas/api-emision.py")) {
            assertTrue(PracticeEligibility.supports(root.resolve(name)), name);
            assertTrue(index.files().get(name).typeable(), name);
        }
        for (String name : java.util.List.of("GUIA.md","00-dominio/DOMINIO.md",
                "04-normativa-sri/FIRMA_LAB.md","03-angular/package.json")) {
            assertFalse(PracticeEligibility.supports(root.resolve(name)), name);
            assertFalse(index.files().get(name).typeable(), name);
        }
        assertFalse(PracticeEligibility.supports(temp.resolve("unrelated.html")));
        assertTrue(PracticeEligibility.supports("ordinary.md"));
        Path old = temp.resolve("v19/angular22/old.txt");
        Files.createDirectories(old.getParent());
        Files.writeString(old,"old cache");
        library.open(pack);
        assertEquals("old cache",Files.readString(old));
    }
}
