package com.mmdev.facturador.catalogo;

import java.util.List;
import java.util.Map;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/catalogos")
public class AdministracionCatalogosController {
    private final AdministracionCatalogos servicio;
    public AdministracionCatalogosController(AdministracionCatalogos servicio) { this.servicio=servicio; }

    @GetMapping("/clientes")
    public List<AdministracionCatalogos.ClienteFila> clientes() { return servicio.clientes(); }

    @PostMapping("/clientes")
    @ResponseStatus(HttpStatus.CREATED)
    public AdministracionCatalogos.ClienteFila crearCliente(@RequestBody AdministracionCatalogos.ClienteDatos datos) {
        return servicio.guardarCliente(null,datos);
    }
    @PutMapping("/clientes/{id}")
    public AdministracionCatalogos.ClienteFila actualizarCliente(@PathVariable long id,@RequestBody AdministracionCatalogos.ClienteDatos datos) {
        return servicio.guardarCliente(id,datos);
    }
    @GetMapping("/productos")
    public List<AdministracionCatalogos.ProductoFila> productos() { return servicio.productos(); }

    @PostMapping("/productos")
    @ResponseStatus(HttpStatus.CREATED)
    public AdministracionCatalogos.ProductoFila crearProducto(@RequestBody AdministracionCatalogos.ProductoDatos datos) {
        return servicio.guardarProducto(null,datos);
    }
    @PutMapping("/productos/{id}")
    public AdministracionCatalogos.ProductoFila actualizarProducto(@PathVariable long id,@RequestBody AdministracionCatalogos.ProductoDatos datos) {
        return servicio.guardarProducto(id,datos);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String,String> invalido(IllegalArgumentException e) { return Map.of("mensaje",e.getMessage()); }

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String,String> duplicado() { return Map.of("mensaje","Código o identificación duplicados."); }
}
