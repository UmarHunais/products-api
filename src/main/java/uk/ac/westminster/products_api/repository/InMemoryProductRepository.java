package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.PhysicalProduct;
import uk.ac.westminster.products_api.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    // Task 14: Seed data moved from ProductService
    public InMemoryProductRepository() {
        save(new PhysicalProduct(null, "Laptop", 200.00, 89.9, "1.2"));
        save(new DigitalProduct(null, "Movie", 300.00, 30.0,"hhtps./lsldlsa"));
    }

    // Task 12: Assign ID if null, put in map, return product
    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(nextId++);
        }
        store.put(product.getId(), product);
        return product;
    }

    // Task 13: Return a copy of store values
    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    // Task 13: Wrap lookup in Optional
    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    // Task 13: Remove by ID
    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}