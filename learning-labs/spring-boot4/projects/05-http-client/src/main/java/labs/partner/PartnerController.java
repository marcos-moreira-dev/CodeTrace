package labs.partner;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

// Registra un controlador REST; Spring convierte el valor devuelto en el cuerpo HTTP.
@RestController
public class PartnerController {
    public record Status(String upstream) {}
    private final PartnerClient client;

    // Spring inyecta las dependencias del único constructor sin necesidad de @Autowired.
    public PartnerController(PartnerClient client) {
        this.client = client;
    }

    // Asocia una petición HTTP GET con este método.
    @GetMapping("/partner-status")
    public Status status() {
        try {
            return new Status(client.status());
        // RestClientException agrupa fallos del cliente HTTP, incluidos estados de error.
        } catch (RestClientException ex) {
            // Traduce el fallo a un estado HTTP mediante una excepción reconocida por Spring MVC.
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Upstream unavailable");
        }
    }
}
