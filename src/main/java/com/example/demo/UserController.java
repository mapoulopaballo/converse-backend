package com.example.demo;

import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/users")

public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/profile/{id}")
    public ResponseEntity<@NonNull UserProfileResponse>getUsername(@PathVariable Long id) {
        return userService.getUserName(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}












