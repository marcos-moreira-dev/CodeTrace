package labs.catalog;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.math.BigDecimal;
@Repository public class MemoryCatalogRepository implements CatalogRepository {
    public List<Product> findAll() {
        return List.of(new Product(1,"Keyboard",new BigDecimal("25.00")),new Product(2,"Mouse",new BigDecimal("10.00")));
    }
}
