package labs.shop.inventory;

import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

/** Public contract of the inventory module. */
// Registra el servicio como bean; su alcance por defecto es singleton.
@Service
public class Inventory {
    private final Map<String, Integer> stock = new HashMap<>(Map.of("CABLE", 5));

    public synchronized int available(String sku) {
        return stock.getOrDefault(sku, 0);
    }

    public synchronized boolean reserve(String sku, int quantity) {
        if (quantity < 1) throw new IllegalArgumentException("Positive quantity required");
        int current = available(sku);
        if (current < quantity) return false;
        stock.put(sku, current - quantity);
        return true;
    }
}
