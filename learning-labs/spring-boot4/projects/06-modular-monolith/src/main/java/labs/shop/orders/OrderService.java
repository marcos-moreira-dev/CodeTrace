package labs.shop.orders;

import labs.shop.inventory.Inventory;
import org.springframework.stereotype.Service;

/** Orders knows only the public operations of Inventory. */
@Service
public class OrderService {
    private final Inventory inventory;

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
