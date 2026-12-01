package Repository;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.PhysicalProduct;
import uk.ac.westminster.products_api.Product;

import java.util.*;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.Assert.assertSame;

@Repository
public class InMemoryProductRepository implements ProductRepository{

    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository(){
        save(new DigitalProduct(null, "E-book", 9.99, "/d1/1", 4.2));
        save(new PhysicalProduct(null, "Monitor", 249.99, 5.4, "60x40"));
    }

    @Override
    public Product save(Product product){
        if(product.getId() ==null){
            product.setId(nextId++);
        }
        store.put(product.getId(), product);
        return product;
    }

    @Override
    public List<Product> findAll(){
        return new ArrayList<>(store.values());
    }
    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }


    @Override
    public void delete(Long id) {
        store.remove(id);
    }

    private InMemoryProductRepository repository;
    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository(); // fresh for every test
    }
    @Test
    void shouldAssignIdWhenSavingNewProduct() {
        Product notes = new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);
        Product saved = repository.save(notes);
        assertNotNull(saved.getId());
        Assertions.assertSame(notes, repository.findById(saved.getId()).get());
    }

}
