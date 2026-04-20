package com.fooddelivery.backend.controller;
import com.fooddelivery.backend.model.Shop;
import com.fooddelivery.backend.repository.ShopRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/shops")
public class ShopController {
    private final ShopRepository repository;
    public ShopController(ShopRepository repository) { this.repository = repository; }

    @GetMapping
    public List<Shop> list() { return repository.findAll(); }
}
