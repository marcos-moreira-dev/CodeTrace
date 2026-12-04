package labs.shop.inventory;

import org.springframework.web.bind.annotation.*;

// Registra un controlador REST; Spring convierte el valor devuelto en el cuerpo HTTP.
@RestController
// Define el prefijo común de las rutas.
@RequestMapping("/inventory")
public class InventoryController {
    public record Stock(int quantity) {}
    private final Inventory inventory;

    // Spring inyecta las dependencias del único constructor sin necesidad de @Autowired.
    public InventoryController(Inventory inventory) {
        this.inventory = inventory;
    }

    // Asocia una petición HTTP GET con este método.
    @GetMapping("/{sku}")
    // PathVariable obtiene un valor del segmento variable de la ruta.
    public Stock stock(@PathVariable("sku") String sku) {
        return new Stock(inventory.available(sku));
    }
}
