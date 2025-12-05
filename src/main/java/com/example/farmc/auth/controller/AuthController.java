package com.example.farmc.auth.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.farmc.auth.dto.LoginRequest;
import com.example.farmc.auth.dto.SignUpRequest; // To enable validation on DTOs
import com.example.farmc.auth.service.AuthService;
import com.example.farmc.user.model.User;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    
    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // ---------------------- SIGNUP ENDPOINT ----------------------
    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody SignUpRequest signUpRequest) {
        try {
            User newUser = authService.registerNewUser(signUpRequest);
            // NOTE: In production, return a success message or a generated JWT, not the full User object
            return new ResponseEntity<>(newUser, HttpStatus.CREATED); 
        } catch (RuntimeException e) {
            // Handle specific exceptions gracefully
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // ---------------------- LOGIN ENDPOINT ----------------------
@PostMapping("/login")
public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
    try {
        User authenticatedUser = authService.authenticateUser(loginRequest);

        // You can replace this dummy token with real JWT if needed
        String dummyToken = "dummy-token-123";

        // Create the response map
        Map<String, Object> response = new HashMap<>();
        response.put("token", dummyToken);
        response.put("user", authenticatedUser); // This will be serialized as JSON

        return ResponseEntity.ok(response);

    } catch (RuntimeException e) {
        Map<String, String> error = new HashMap<>();
        error.put("error", "Authentication failed: " + e.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
    }
}

}