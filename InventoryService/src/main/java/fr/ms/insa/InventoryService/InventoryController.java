package fr.ms.insa.InventoryService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/products")
public class InventoryController {

    private final ProductRepository repository;

    public InventoryController(ProductRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        product.setId(null);
        return repository.save(product);
    }

    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable Long id,
            @RequestBody Product product) {

        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        product.setId(id);
        return repository.save(product);
    }

    @PutMapping("/{id}/reduce")
    public boolean reduceStock(
            @PathVariable Long id,
            @RequestParam int quantity) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (quantity <= 0 || product.getQuantity() < quantity) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Insufficient stock");
        }

        product.setQuantity(product.getQuantity() - quantity);
        repository.save(product);

        return true;
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        repository.deleteById(id);
    }

    @GetMapping("/{id}/availability")
    public boolean checkAvailability(
            @PathVariable Long id,
            @RequestParam int quantity) {

        Product product = repository.findById(id).orElse(null);

        return product != null
                && quantity > 0
                && product.getQuantity() >= quantity;
    }
}