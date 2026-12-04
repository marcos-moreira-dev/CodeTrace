package com.mmdev.facturador.cobros;

import java.util.Map;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/cobros")
public class CobrosController {
    private final CobrosService servicio;
    public CobrosController(CobrosService servicio) { this.servicio=servicio; }
    @GetMapping("/{id}")
    public CobrosService.Saldo saldo(@PathVariable long id) { return servicio.consultar(id); }
    @PostMapping("/{id}")
    public CobrosService.Saldo registrar(@PathVariable long id,@RequestBody CobrosService.Solicitud solicitud) {
        return servicio.registrar(id,solicitud);
    }
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String,String> invalido(IllegalArgumentException e) { return Map.of("mensaje",e.getMessage()); }
    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String,String> conflicto() { return Map.of("mensaje","Clave de cobro ya utilizada."); }
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String,String>> estado(ResponseStatusException e) {
        return ResponseEntity.status(e.getStatusCode()).body(Map.of("mensaje",e.getReason()));
    }
}
