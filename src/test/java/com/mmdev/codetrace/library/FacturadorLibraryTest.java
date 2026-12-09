package com.mmdev.codetrace.library;

import com.mmdev.codetrace.reference.PracticeEligibility;
import com.mmdev.codetrace.reference.ReferenceCatalogue;
import java.nio.file.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class FacturadorLibraryTest {
    @TempDir Path temp;

    @Test void exportFacturadorStudyCopy() throws Exception {
        String folder = System.getProperty("codetrace.facturadorExport");
        org.junit.jupiter.api.Assumptions.assumeTrue(folder != null && !folder.isBlank());
        new BuiltInLibrary(Path.of(folder)).open(BuiltInLibrary.FACTURADOR);
    }

    @Test void opensOneIntegratedProjectWithoutChangingOtherCollections() throws Exception {
        var library = new BuiltInLibrary(temp.resolve("v20"));
        var pack = BuiltInLibrary.FACTURADOR;
        assertEquals(19, library.allPacks().size());
        assertEquals(1, library.projectCount(pack));
        assertEquals(16, library.projectCount(BuiltInLibrary.ANGULAR));
        Path root = library.open(pack);
        assertEquals("GUIA.md", library.entries(pack).getFirst());
        assertTrue(library.entries(pack).size() >= 149);
        for (String name : library.entries(pack))
            assertTrue(Files.isRegularFile(root.resolve(name)), name);
        assertTrue(Files.isRegularFile(root.resolve("01-postgresql/docs/BUILD_ORDER.md")));
        assertTrue(Files.isRegularFile(root.resolve("02-spring-boot/docs/BUILD_ORDER.md")));
        assertTrue(Files.isRegularFile(root.resolve("03-angular/docs/BUILD_ORDER.md")));
        assertTrue(Files.isRegularFile(root.resolve("03-angular/proxy.conf.json")));
        assertTrue(Files.isRegularFile(root.resolve("03-angular/docs/capturas/factura-practica.pdf")));
        assertTrue(Files.readString(root.resolve("EJECUCION.md")).contains("01-postgresql/src/$archivo"));
        assertTrue(Files.readString(root.resolve("03-angular/angular.json")).contains("\"src/main.ts\""));
        assertTrue(Files.readString(root.resolve("03-angular/tests/modelos.test.ts")).contains("../src/modelos"));
        assertFalse(Files.exists(root.resolve("03-angular/app.ts")));
        for (String line : Files.readAllLines(root.resolve("EVIDENCIAS-SHA256.txt"))) {
            if (line.isBlank()) continue;
            String[] pair = line.split("\\s+", 2);
            byte[] bytes = Files.readAllBytes(root.resolve(pair[1]));
            assertEquals(pair[0], java.util.HexFormat.of().formatHex(
                    java.security.MessageDigest.getInstance("SHA-256").digest(bytes)), pair[1]);
        }
        var index = ReferenceCatalogue.scan(root);
        for (String name : java.util.List.of("01-postgresql/src/01_schema.sql",
                "02-spring-boot/src/main/java/com/mmdev/facturador/dominio/CalculadoraFactura.java",
                "03-angular/src/app.ts", "03-angular/src/app.html", "03-angular/src/app.css",
                "06-pruebas/api-emision.py")) {
            assertTrue(PracticeEligibility.supports(root.resolve(name)), name);
            assertTrue(index.files().get(name).typeable(), name);
        }
        for (String name : java.util.List.of("GUIA.md","00-dominio/DOMINIO.md",
                "04-normativa-sri/FIRMA_LAB.md","03-angular/package.json")) {
            assertFalse(PracticeEligibility.supports(root.resolve(name)), name);
            assertFalse(index.files().get(name).typeable(), name);
        }
        assertTrue(PracticeEligibility.supports(temp.resolve("unrelated.html")));
        assertTrue(PracticeEligibility.supports("ordinary.md"));
        Path old = temp.resolve("v19/angular22/old.txt");
        Files.createDirectories(old.getParent());
        Files.writeString(old,"old cache");
        library.open(pack);
        assertEquals("old cache",Files.readString(old));
    }
}
