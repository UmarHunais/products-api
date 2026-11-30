package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    // Task 15: Depend on the ProductRepository interface, never InMemoryProductRepository
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Task 16: Delegate storage operations to repository
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product addProduct(Product product) {
        return repository.save(product);
    }

    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public void deleteProduct(Long id) {
        getProductById(id); // Throws ProductNotFoundException (404) if id does not exist
        repository.delete(id);
    }

    // Business/filtering logic stays in the service, fetching data via repository.findAll()
    public List<Product> findByName(String name) {
        if (name == null) {
            return List.of();
        }
        return repository.findAll().stream()
                .filter(p -> p.getName() != null && p.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();
        for (Product p : repository.findAll()) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }
}