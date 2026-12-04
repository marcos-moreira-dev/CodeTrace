package com.mmdev.facturador.facturacion;

import com.mmdev.facturador.clientes.Cliente;
import com.mmdev.facturador.clientes.ClienteRepository;
import java.util.List;
import java.util.Map;
import org.springframework.dao.ConcurrencyFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class BorradorController {
    private final BorradorService servicio;
    private final ClienteRepository clientes;
    public BorradorController(BorradorService servicio, ClienteRepository clientes) {
        this.servicio = servicio;
        this.clientes = clientes;
    }

    @GetMapping("/clientes")
    public List<Cliente> clientes() { return clientes.listar(); }

    @PostMapping("/borradores")
    @ResponseStatus(HttpStatus.CREATED)
    public Borrador crear(@RequestBody BorradorSolicitud solicitud) {
        return servicio.guardar(null, solicitud);
    }

    @GetMapping("/borradores/{id}")
    public Borrador obtener(@PathVariable long id) { return servicio.obtener(id); }

    @PutMapping("/borradores/{id}")
    public Borrador actualizar(@PathVariable long id, @RequestBody BorradorSolicitud solicitud) {
        return servicio.guardar(id, solicitud);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> invalido(IllegalArgumentException error) {
        return Map.of("mensaje", error.getMessage());
    }

    // REPEATABLE READ puede detectar una modificación concurrente al escribir.
    @ExceptionHandler(ConcurrencyFailureException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> conflicto() {
        return Map.of("mensaje", "Conflicto concurrente; vuelve a cargar el borrador.");
    }
}
