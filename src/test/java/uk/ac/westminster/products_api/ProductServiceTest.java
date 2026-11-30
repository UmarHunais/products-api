package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    // Matching your own DigitalProduct and PhysicalProduct constructors
    private final Product ebook = new DigitalProduct(1L, "E-book", 9.99, 4.2, "/dl/1");
    private final Product monitor = new PhysicalProduct(2L, "Monitor", 249.99, 5.4, "60x40");

    // Task 8: Test listing all products
    @Test
    void shouldReturnAllProducts() {
        when(repository.findAll()).thenReturn(List.of(ebook, monitor));

        List<Product> result = service.getAllProducts();

        assertEquals(2, result.size());
        assertEquals("E-book", result.get(0).getName());
    }

    // Task 9 (Path 1): Product found
    @Test
    void shouldReturnProductById() {
        when(repository.findById(1L)).thenReturn(Optional.of(ebook));

        Product result = service.getProductById(1L);

        assertEquals("E-book", result.getName());
        assertEquals(9.99, result.getPrice(), 0.001);
    }

    // Task 9 (Path 2): Product not found -> throws ProductNotFoundException
    @Test
    void shouldThrowExceptionWhenProductNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class,
                () -> service.getProductById(99L));
    }

    // Task 12: Verify save() is called when adding a new product
    @Test
    void shouldSaveNewProduct() {
        Product notes = new DigitalProduct(null, "Course notes", 4.99, 1.1, "/dl/2");
        when(repository.save(notes)).thenReturn(notes);

        Product result = service.addProduct(notes);

        verify(repository).save(notes);
        assertEquals("Course notes", result.getName());
    }

    // Task 14 (Path 1): Verify delete() is called when product exists
    @Test
    void shouldDeleteProductWhenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(ebook));

        service.deleteProduct(1L);

        verify(repository).delete(1L);
    }

    // Task 14 (Path 2): Verify exception is thrown and delete() is NEVER called when missing
    @Test
    void shouldNotDeleteWhenProductMissing() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class,
                () -> service.deleteProduct(99L));

        verify(repository, never()).delete(any());
    }
}