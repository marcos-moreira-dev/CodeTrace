package labs.catalog;
import org.springframework.stereotype.Service;
import java.util.*;
// Estereotipo para registrar un bean de servicio en el contexto Spring.
@Service
public final class CatalogService {
    private final CatalogRepository repo;
    // Spring resuelve las dependencias del único constructor sin requerir @Autowired.
    public CatalogService(CatalogRepository repo) {
        this.repo=repo;
    }
    public List<Product> search(String query) {
        String q=query.strip().toLowerCase(Locale.ROOT);
        return repo.findAll().stream().filter(p->p.name().toLowerCase(Locale.ROOT).contains(q)).toList();
    }
}
