package com.mmdev.facturador.sri;

import java.util.Map;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/simulador")
public class SimuladorController {
    private final DocumentosDemo documentos;
    public SimuladorController(DocumentosDemo documentos) { this.documentos=documentos; }
    public record Solicitud(String escenario) {}

    // Paso explícito de laboratorio. No hay scheduler ni llamadas al SRI real.
    @PostMapping("/{id}/procesar")
    public DocumentosDemo.Resultado procesar(@PathVariable long id,@RequestBody Solicitud solicitud) {
        return documentos.procesar(id,solicitud.escenario());
    }

    @GetMapping("/{id}/estado")
    public DocumentosDemo.Situacion estado(@PathVariable long id) {
        return documentos.situacion(id);
    }

    @GetMapping(value="/{id}/xml",produces="application/xml")
    public ResponseEntity<byte[]> xml(@PathVariable long id) {
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,
                "attachment; filename=factura-demo-"+id+".xml").body(documentos.xml(id));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String,String> invalido(IllegalArgumentException e) {
        return Map.of("mensaje",e.getMessage());
    }
}
