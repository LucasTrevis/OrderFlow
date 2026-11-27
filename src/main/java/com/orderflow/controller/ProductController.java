package com.orderflow.controller;

import com.orderflow.domain.Product;
import com.orderflow.dto.CreateProductRequest;
import com.orderflow.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductRepository repository;
    public ProductController(ProductRepository repository) { this.repository = repository; }

    @PostMapping
    public Product create(@Valid @RequestBody CreateProductRequest request) {
        return repository.save(new Product(request.name(), request.price(), request.stock()));
    }

    @GetMapping
    public List<Product> findAll() { return repository.findAll(); }
}
