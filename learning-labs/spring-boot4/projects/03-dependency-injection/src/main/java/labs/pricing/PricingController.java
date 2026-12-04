package labs.pricing;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

// Registra un controlador REST; los valores devueltos se escriben en el cuerpo HTTP.
@RestController
// Define el prefijo común de las rutas del controlador.
@RequestMapping("/quotes")
public class PricingController {
    public record Quote(long totalCents) {}
    private final PricingService service;

    // Spring resuelve las dependencias del único constructor sin requerir @Autowired.
    public PricingController(PricingService service) {
        this.service = service;
    }

    // Asocia una petición HTTP GET con este método.
    @GetMapping
    // RequestParam obtiene un parámetro de la URL; puede definir un valor por defecto.
    public Quote quote(@RequestParam("cents") long cents) {
        try {
            return new Quote(service.quote(cents));
        } catch (IllegalArgumentException ex) {
            // ResponseStatusException comunica un estado HTTP de error al framework.
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage());
        }
    }
}
