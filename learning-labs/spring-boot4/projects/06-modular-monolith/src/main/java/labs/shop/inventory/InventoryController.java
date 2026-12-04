package labs.shop.inventory;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
    public record Stock(int quantity) {}
    private final Inventory inventory;

    public InventoryController(Inventory inventory) {
        this.inventory = inventory;
    }

    @GetMapping("/{sku}")
    public Stock stock(@PathVariable("sku") String sku) {
        return new Stock(inventory.available(sku));
    }
}
