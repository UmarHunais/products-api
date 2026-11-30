package uk.ac.westminster.products_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.Product;
import uk.ac.westminster.products_api.repository.InMemoryProductRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setup() {
        repository = new InMemoryProductRepository(); // fresh instance before every test
    }

    @Test
    void shouldAssignIdWhenSavingNewProduct() {
        Product notes = new DigitalProduct(null, "Course notes", 4.99, 1.1, "/dl/2");

        Product saved = repository.save(notes);

        assertNotNull(saved.getId());
        assertSame(notes, repository.findById(saved.getId()).get());
    }

    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {
        Optional<Product> result = repository.findById(999L);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldDeleteProduct() {
        Product notes = new DigitalProduct(null, "Course notes", 4.99, 1.1, "/dl/2");
        Product saved = repository.save(notes);
        Long id = saved.getId();

        repository.delete(id);

        assertTrue(repository.findById(id).isEmpty());
    }
}