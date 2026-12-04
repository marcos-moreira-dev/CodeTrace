package labs.catalog;
import org.springframework.web.bind.annotation.*;
import java.util.List;
// Registra un controlador REST; los valores devueltos se escriben en el cuerpo HTTP.
@RestController
// Define el prefijo común de las rutas del controlador.
@RequestMapping("/products")
public final class CatalogController {
    private final CatalogService service;
    // Spring resuelve las dependencias del único constructor sin requerir @Autowired.
    public CatalogController(CatalogService service) {
        this.service=service;
    }
    // Asocia una petición HTTP GET con este método.
    @GetMapping
    // RequestParam obtiene un parámetro de la URL; puede definir un valor por defecto.
    public List<Product> list(@RequestParam(name="q",defaultValue="") String query) {
        return service.search(query);
    }
}
