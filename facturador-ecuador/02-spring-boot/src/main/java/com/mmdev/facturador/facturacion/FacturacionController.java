package com.mmdev.facturador.facturacion;

import java.util.List;
import java.util.Map;
import com.mmdev.facturador.catalogo.CatalogoRepository;
import com.mmdev.facturador.catalogo.Producto;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class FacturacionController {
    private final CatalogoRepository catalogo;
    private final VistaPreviaService servicio;

    public FacturacionController(CatalogoRepository catalogo, VistaPreviaService servicio) {
        this.catalogo = catalogo;
        this.servicio = servicio;
    }

    @GetMapping("/productos")
    public List<Producto> productos() {
        return catalogo.listar();
    }

    @PostMapping("/facturas/vista-previa")
    public VistaPrevia vistaPrevia(@RequestBody VistaPreviaSolicitud solicitud) {
        return servicio.calcular(solicitud);
    }

    // Los errores de dominio se convierten en HTTP 400, no en errores internos.
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> error(IllegalArgumentException error) {
        return Map.of("mensaje", error.getMessage());
    }
}
