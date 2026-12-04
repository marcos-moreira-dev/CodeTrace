package com.mmdev.facturador.facturacion;

import java.util.Map;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/correcciones")
public class CorreccionController {
    private final CorreccionService servicio;
    public CorreccionController(CorreccionService servicio) { this.servicio=servicio; }

    @GetMapping("/{id}")
    public CorreccionService.Nota consultar(@PathVariable long id) { return servicio.consultar(id); }
    @PostMapping("/{id}")
    public CorreccionService.Nota corregir(@PathVariable long id,@RequestBody CorreccionService.Solicitud s) {
        return servicio.corregir(id,s);
    }
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String,String> invalido(IllegalArgumentException e) { return Map.of("mensaje",e.getMessage()); }
    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String,String> conflicto() { return Map.of("mensaje","La clave de corrección ya está utilizada"); }
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String,String>> estado(ResponseStatusException e) {
        return ResponseEntity.status(e.getStatusCode()).body(Map.of("mensaje",e.getReason()));
    }
}
