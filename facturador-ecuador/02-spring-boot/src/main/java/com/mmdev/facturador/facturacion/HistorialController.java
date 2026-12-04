package com.mmdev.facturador.facturacion;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/historial")
public class HistorialController {
    private final HistorialService servicio;
    public HistorialController(HistorialService servicio) { this.servicio = servicio; }

    @GetMapping
    public List<HistorialService.Fila> listar() { return servicio.listar(); }

    @GetMapping("/{id}")
    public HistorialService.Documento detalle(@PathVariable long id) { return servicio.detalle(id); }
}
