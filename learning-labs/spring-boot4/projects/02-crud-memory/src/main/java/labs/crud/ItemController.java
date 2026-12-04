package labs.crud;

import java.net.URI;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/items")
public class ItemController {
    private final ItemStore store;

    public ItemController(ItemStore store) {
        this.store = store;
    }

    @GetMapping
    public List<Item> all() {
        return store.all();
    }

    @GetMapping("/{id}")
    public Item find(@PathVariable("id") long id) {
        return store.find(id).orElseThrow(ItemController::notFound);
    }

    @PostMapping
    public ResponseEntity<Item> create(@RequestBody ItemInput input) {
        check(input);
        Item item = store.add(input);
        return ResponseEntity.created(URI.create("/items/" + item.id())).body(item);
    }

    @PutMapping("/{id}")
    public Item replace(@PathVariable("id") long id, @RequestBody ItemInput input) {
        check(input);
        return store.replace(id, input).orElseThrow(ItemController::notFound);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") long id) {
        if (!store.delete(id)) throw notFound();
    }

    private static void check(ItemInput input) {
        if (!input.valid()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid item");
        }
    }

    private static ResponseStatusException notFound() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found");
    }
}
