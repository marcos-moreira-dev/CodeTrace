package labs.shop.orders;

import labs.shop.inventory.Inventory;
import org.springframework.stereotype.Service;

/** Orders knows only the public operations of Inventory. */
// Registra el servicio como bean; su alcance por defecto es singleton.
@Service
public class OrderService {
    private final Inventory inventory;

    // Spring inyecta las dependencias del único constructor sin necesidad de @Autowired.
    public OrderService(Inventory inventory) {
        this.inventory = inventory;
    }

    public OrderResult place(OrderInput input) {
        if (input.sku() == null || input.sku().isBlank() || input.quantity() < 1) {
            throw new IllegalArgumentException("Invalid order");
        }
        if (!inventory.reserve(input.sku(), input.quantity())) {
            throw new IllegalStateException("Insufficient stock");
        }
        return new OrderResult(input.sku(), input.quantity());
    }
}
