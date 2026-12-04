package com.mmdev.facturador.documentos;

import com.mmdev.facturador.facturacion.HistorialService;
import java.io.IOException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/documentos")
public class PdfController {
    private final HistorialService historial;
    public PdfController(HistorialService historial) { this.historial=historial; }

    @GetMapping(value="/{id}/pdf",produces=MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> pdf(@PathVariable long id) throws IOException {
        var documento=historial.detalle(id);
        byte[] pdf;
        try { pdf=new PdfPractica().generar(documento); }
        catch(IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY,
                    "La fuente de práctica no admite algún carácter histórico");
        }
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=factura-practica-"+id+".pdf")
                .cacheControl(CacheControl.noStore())
                .body(pdf);
    }
}
