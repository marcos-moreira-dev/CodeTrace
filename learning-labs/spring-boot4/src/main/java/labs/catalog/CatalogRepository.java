package labs.catalog;
import java.util.List;
public interface CatalogRepository {
    List<Product> findAll();
}
