package com.mmdev.facturador.documentos;

import com.mmdev.facturador.facturacion.HistorialService.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Collections;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.text.PDFTextStripper;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PdfPracticaTest {
    @Test void conservaContenidoYMarcaEnTodasLasPaginas() throws Exception {
        var d=new Documento(new Fila(1,"001-001-000000001",LocalDate.of(2026,12,4),
                "Comprador de práctica","EMITIDO","AUTORIZADO","2750.00"),"CLIENTE-A","Delta Informática",
                "2500.00","0.00","2500.00","250.00",
                Collections.nCopies(100,new Linea("Teclado de prueba","1","25","0","2.50","27.50")),
                List.of(new FormaPago("DEMO_EFECTIVO","2750.00",0)));
        try(var doc=Loader.loadPDF(new PdfPractica().generar(d))) {
            assertTrue(doc.getNumberOfPages()>1);
            var extractor=new PDFTextStripper();
            String texto=extractor.getText(doc);
            assertTrue(texto.contains("Comprador de práctica"));
            assertTrue(texto.contains("TOTAL USD 2750.00"));
            assertEquals(100,texto.split("Teclado de prueba",-1).length-1);
            for(int p=1;p<=doc.getNumberOfPages();p++) {
                extractor.setStartPage(p);
                extractor.setEndPage(p);
                assertTrue(extractor.getText(doc).contains("SIN VALIDEZ TRIBUTARIA"));
            }
        }
    }
}
