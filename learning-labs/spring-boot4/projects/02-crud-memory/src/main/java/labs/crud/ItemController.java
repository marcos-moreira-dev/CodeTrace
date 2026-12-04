package labs.crud;

import java.net.URI;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

// Registra un controlador REST; los valores devueltos se escriben en el cuerpo HTTP.
@RestController
// Define el prefijo común de las rutas del controlador.
@RequestMapping("/items")
public class ItemController {
    private final ItemStore store;

    // Spring resuelve las dependencias del único constructor sin requerir @Autowired.
    public ItemController(ItemStore store) {
        this.store = store;
    }

    // Asocia una petición HTTP GET con este método.
    @GetMapping
    public List<Item> all() {
        return store.all();
    }

    @GetMapping("/{id}")
    // PathVariable convierte un segmento de la ruta en un argumento del método.
    public Item find(@PathVariable("id") long id) {
        return store.find(id).orElseThrow(ItemController::notFound);
    }

    // Asocia una petición HTTP POST con este método.
    @PostMapping
    // RequestBody deserializa el JSON de entrada al tipo Java declarado.
    public ResponseEntity<Item> create(@RequestBody ItemInput input) {
        check(input);
        Item item = store.add(input);
        // ResponseEntity permite devolver HTTP 201, cabecera Location y cuerpo.
        return ResponseEntity.created(URI.create("/items/" + item.id())).body(item);
    }

    // Asocia una petición HTTP PUT con este método.
    @PutMapping("/{id}")
    public Item replace(@PathVariable("id") long id, @RequestBody ItemInput input) {
        check(input);
        return store.replace(id, input).orElseThrow(ItemController::notFound);
    }

    // Asocia una petición HTTP DELETE con este método.
    @DeleteMapping("/{id}")
    // Establece el código HTTP que se devuelve si el método termina correctamente.
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") long id) {
        if (!store.delete(id)) throw notFound();
    }

    private static void check(ItemInput input) {
        if (!input.valid()) {
            // ResponseStatusException comunica un estado HTTP de error al framework.
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid item");
        }
    }

    private static ResponseStatusException notFound() {
        // ResponseStatusException representa un error con un código HTTP específico.
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found");
    }
}
