package uk.ac.westminster.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController


public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @Operation(summary = "get all products",
    description = "Returns every product in the catalogue.")
    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }


    @Operation(summary = "get a product by ID",
            description = "Returns one product. Responds 404 Not Found \"\n" +
                    "+ \"if no product has this id")
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }


    @Operation(summary = "Create a Product",
            description = "Creates a Product")
    @PostMapping("/products")
    public Product addProduct(@RequestBody DigitalProduct product){
        return productService.addProduct(product);
    }

    @Operation(summary = "Deletes a Product",
            description = "Deletes a product by ID")
    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
    }

    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name){
        return productService.findByName(name);
    }

    @GetMapping("/products/summaries")
    public List<String> getSummaries(){
        return productService.getAllSummaries();
    }



}
