package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<UserProfileResponse>getUserName(Long id) {
        return userRepository.findById(id).map(user -> new UserProfileResponse(user.getFirstName() , user.getLastName()));
    }

    public ResponseEntity<?> registerNewUser(UserRegistrationRequest request) {

        if(request.getFirstName() == null || request.getFirstName().trim().isEmpty() || request.getLastName() == null || request.getLastName().trim().isEmpty() || request.getEmailAddress() == null || request.getEmailAddress().trim().isEmpty() ||  request.getPasswordHash() == null || request.getPasswordHash().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("All fields must be filled.");
        }

        if(userRepository.existsByEmail(request.getEmailAddress())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email is already in use.");
        }

        Users newUser = new Users();
        newUser.setFirstName(request.getFirstName());
        newUser.setLastName(request.getLastName());
        newUser.setEmail(request.getEmailAddress());
        newUser.setPasswordHash(request.getPasswordHash());

        userRepository.save(newUser);

        return ResponseEntity.ok("User registered successfully!");
    }

    public ResponseEntity<?> authenticateUser(UserLoginRequest request) {
        if(request.getEmailAddress() == null || request.getEmailAddress().trim().isEmpty() || request.getPasswordHash() == null || request.getPasswordHash().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("All fields must be filled.");
        }

        Users user = userRepository.findByEmail(request.getEmailAddress());
        if(user == null) {
            return  ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Account not found. Please sign up.");
        }

        if(!user.getPasswordHash().equals(request.getPasswordHash())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid password.");
        }

        return  ResponseEntity.ok("Login successful!");
    }
}







