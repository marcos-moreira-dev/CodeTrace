package labs.booking;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

// Registra un controlador REST; Spring convierte el valor devuelto en el cuerpo HTTP.
@RestController
// Define el prefijo común de las rutas.
@RequestMapping("/bookings")
public class BookingController {
    private final BookingService service;

    // Spring inyecta las dependencias del único constructor sin necesidad de @Autowired.
    public BookingController(BookingService service) {
        this.service = service;
    }

    // Asocia una petición HTTP POST con este método.
    @PostMapping
    // Fija el código de estado HTTP de la respuesta.
    @ResponseStatus(HttpStatus.CREATED)
    // RequestBody convierte el cuerpo JSON al tipo Java declarado mediante un conversor HTTP.
    public Booking reserve(@RequestBody BookingInput input) {
        return service.reserve(input);
    }
}
