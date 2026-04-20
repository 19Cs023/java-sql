package com.fooddelivery.backend.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @PostMapping("/signin")
    public ResponseEntity<?> signin() {
        return ResponseEntity.ok("Signin endpoint (TODO: implement JWT)");
    }

    @PostMapping("/signout")
    public ResponseEntity<?> signout() {
        return ResponseEntity.ok("Signout endpoint");
    }
}
