package Repository;

import uk.ac.westminster.products_api.Product;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    Optional<Product> findById(Long id);

    Product save(Product product);

    void delete(Long id);

    List<Product> findAll();
}
