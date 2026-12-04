package com.mmdev.facturador.facturacion;

import java.util.Map;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.ConcurrencyFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/facturas")
public class EmisionController {
    private final EmisionService servicio;
    public EmisionController(EmisionService servicio) { this.servicio = servicio; }

    @PostMapping("/{id}/emitir")
    public FacturaEmitida emitir(@PathVariable long id, @RequestBody EmisionSolicitud solicitud) {
        return servicio.emitir(id, solicitud);
    }
    @GetMapping("/{id}")
    public FacturaEmitida obtener(@PathVariable long id) { return servicio.obtener(id); }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String,String> invalido(IllegalArgumentException e) { return Map.of("mensaje",e.getMessage()); }

    @ExceptionHandler({DataIntegrityViolationException.class,ConcurrencyFailureException.class})
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String,String> conflicto() { return Map.of("mensaje","Conflicto de emisión; consulta el documento existente."); }

    @ExceptionHandler(ResponseStatusException.class)
    public org.springframework.http.ResponseEntity<Map<String,String>> estado(ResponseStatusException e) {
        return org.springframework.http.ResponseEntity.status(e.getStatusCode())
                .body(Map.of("mensaje",e.getReason()==null?"Operación no disponible":e.getReason()));
    }
}
