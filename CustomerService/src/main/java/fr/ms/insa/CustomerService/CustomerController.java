package fr.ms.insa.CustomerService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Customer getCustomer(@PathVariable Long id) {
        Customer customer = customerService.getCustomer(id);

        if (customer == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        return customer;
    }

    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer) {
        return customerService.addCustomer(customer);
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable Long id,
                                   @RequestBody Customer customer) {
        Customer updated = customerService.updateCustomer(id, customer);

        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        return updated;
    }

    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable Long id) {
        if (!customerService.deleteCustomer(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
}