package com.example.farmc.auth.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.farmc.auth.dto.LoginRequest;
import com.example.farmc.auth.dto.SignUpRequest; // Assuming Spring Security is used
import com.example.farmc.user.model.User;
import com.example.farmc.user.repository.UserRepository;

@Service
public class AuthService {
    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    private final UserRepository userRepository;
    // NOTE: You must include Spring Security and its PasswordEncoder for a secure app
    // private final PasswordEncoder passwordEncoder; 

    @Autowired
    public AuthService(UserRepository userRepository /*, PasswordEncoder passwordEncoder */) {
        this.userRepository = userRepository;
        // this.passwordEncoder = passwordEncoder;
    }

    // ---------------------- SIGNUP LOGIC ----------------------
    public User registerNewUser(SignUpRequest signUpRequest) {
        if (userRepository.findByEmail(signUpRequest.getEmail()).isPresent()) {
            throw new RuntimeException("Email is already in use!"); // Use a custom exception here
        }
        // 1. Create User Model from DTO
        User newUser = new User();
        newUser.setFirstName(signUpRequest.getFirstName());
        newUser.setLastName(signUpRequest.getLastName());
        newUser.setEmail(signUpRequest.getEmail());
        newUser.setRole(signUpRequest.getRole());
        newUser.setPassword(signUpRequest.getPassword()); 

        // 3. Save to MongoDB
        return userRepository.save(newUser);
    }
    
    // ---------------------- LOGIN LOGIC ----------------------
    public User authenticateUser(LoginRequest loginRequest) {
        logger.info("🔐 Authenticating user with email: {}", loginRequest.getEmail());

        User user = userRepository.findByEmail(loginRequest.getEmail())
            .orElseThrow(() -> {
                logger.warn("⚠️  User not found with email: {}", loginRequest.getEmail());
                return new RuntimeException("Invalid credentials");
            });

        if (!loginRequest.getPassword().equals(user.getPassword())) {
            logger.warn("❌ Password mismatch for user: {}", loginRequest.getEmail());
            throw new RuntimeException("Invalid credentials");
        }

        logger.info("✅ User authenticated successfully: {}", user.getEmail());
        return user;
    }
}