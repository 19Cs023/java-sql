package com.fooddelivery.backend.controller;
import com.fooddelivery.backend.model.User;
import com.fooddelivery.backend.repository.UserRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepository repository;
    public UserController(UserRepository repository) { this.repository = repository; }

    @PostMapping
    public User create(@RequestBody User user) { return repository.save(user); }
    
    @GetMapping
    public List<User> list() { return repository.findAll(); }

    @GetMapping("/{id}")
    public User get(@PathVariable Long id) { return repository.findById(id).orElse(null); }

    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User user) { 
        user.setId(id); return repository.save(user); 
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repository.deleteById(id); }
}
