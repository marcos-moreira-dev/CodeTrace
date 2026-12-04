package labs.shop.orders;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

// Registra un controlador REST; Spring convierte el valor devuelto en el cuerpo HTTP.
@RestController
// Define el prefijo común de las rutas.
@RequestMapping("/orders")
public class OrderController {
    private final OrderService service;

    // Spring inyecta las dependencias del único constructor sin necesidad de @Autowired.
    public OrderController(OrderService service) {
        this.service = service;
    }

    // Asocia una petición HTTP POST con este método.
    @PostMapping
    // Fija el código de estado HTTP de la respuesta.
    @ResponseStatus(HttpStatus.CREATED)
    // RequestBody convierte el cuerpo JSON al tipo Java declarado mediante un conversor HTTP.
    public OrderResult place(@RequestBody OrderInput input) {
        try {
            return service.place(input);
        } catch (IllegalArgumentException ex) {
            // Traduce el fallo a un estado HTTP mediante una excepción reconocida por Spring MVC.
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage());
        } catch (IllegalStateException ex) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, ex.getMessage());
        }
    }
}
