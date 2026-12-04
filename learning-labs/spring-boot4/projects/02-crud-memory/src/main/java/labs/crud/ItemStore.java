package labs.crud;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;

/** One in-memory store; synchronized operations avoid concurrent map writes. */
// Registra un bean de acceso a datos; Spring puede traducir excepciones de persistencia compatibles.
@Repository
public class ItemStore {
    private final Map<Long, Item> items = new LinkedHashMap<>();
    private long nextId = 1;

    public synchronized List<Item> all() {
        return List.copyOf(items.values());
    }

    public synchronized Optional<Item> find(long id) {
        return Optional.ofNullable(items.get(id));
    }

    public synchronized Item add(ItemInput input) {
        Item item = new Item(nextId++, input.name().strip(), input.quantity());
        items.put(item.id(), item);
        return item;
    }

    public synchronized Optional<Item> replace(long id, ItemInput input) {
        if (!items.containsKey(id)) return Optional.empty();
        Item item = new Item(id, input.name().strip(), input.quantity());
        items.put(id, item);
        return Optional.of(item);
    }

    public synchronized boolean delete(long id) {
        return items.remove(id) != null;
    }
}
