package com.fooddelivery.backend.controller;
import com.fooddelivery.backend.model.Product;
import com.fooddelivery.backend.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductRepository repository;
    public ProductController(ProductRepository repository) { this.repository = repository; }

    @GetMapping
    public List<Product> list() { return repository.findAll(); }
}
