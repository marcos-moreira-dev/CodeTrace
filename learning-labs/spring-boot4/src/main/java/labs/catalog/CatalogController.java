package labs.catalog;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/products") public final class CatalogController {
    private final CatalogService service;
    public CatalogController(CatalogService service) {
        this.service=service;
    }
    @GetMapping public List<Product> list(@RequestParam(name="q",defaultValue="") String query) {
        return service.search(query);
    }
}
