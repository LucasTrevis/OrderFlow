package com.orderflow.controller;

import com.orderflow.domain.Customer;
import com.orderflow.dto.CreateCustomerRequest;
import com.orderflow.repository.CustomerRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerRepository repository;
    public CustomerController(CustomerRepository repository) { this.repository = repository; }

    @PostMapping
    public Customer create(@Valid @RequestBody CreateCustomerRequest request) {
        return repository.save(new Customer(request.name(), request.email()));
    }

    @GetMapping
    public List<Customer> findAll() { return repository.findAll(); }
}
