package com.example.custmangcrud;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerRepository repo;

    public CustomerController(CustomerRepository repo) {
        this.repo = repo;
    }

    // READ ALL
    @GetMapping
    public List<Customer> getAll() {
        return repo.findAll();
    }

    // CREATE
    @PostMapping
    public String addCustomer(@RequestBody Customer customer) {
        repo.save(customer);
        return "Customer added successfully";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Customer deleted!";
        }
        return "Customer not found!";
    }

    // UPDATE
    @PutMapping("/{id}")
    public String updateCustomer(@PathVariable int id,
                                 @RequestBody Customer updatedCustomer) {

        return repo.findById(id)
                .map(customer -> {
                    customer.setName(updatedCustomer.getName());
                    customer.setAddress(updatedCustomer.getAddress());
                    repo.save(customer);
                    return "Customer updated successfully";
                })
                .orElse("Customer not updated");
    }
}
