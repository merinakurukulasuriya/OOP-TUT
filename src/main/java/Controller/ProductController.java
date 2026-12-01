package Controller;

import org.springframework.web.bind.annotation.*;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.Product;
import Service.ProductService;

import java.util.List;


@RestController
//@RequestMapping("/products")

public class ProductController {
//    @GetMapping("/{id}")
//    public Product getById(@PathVariable Long id) {
//        return new Product(id, "Laptop", 999.99);
//


    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id).orElse(null);
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody DigitalProduct product) {
//        (This is a temporary fix)
        return productService.addProduct(product);
    }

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



