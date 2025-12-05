package com.example.farmc.user.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service; // From your shared 'exception' package

import com.example.farmc.exception.ResourceNotFoundException;
import com.example.farmc.user.model.User;
import com.example.farmc.user.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired // Dependency Injection
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    public User findUserById(String id) {
        return userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
    }

    public User saveUser(User user) {
        // Here you would add business rules, such as:
        // 1. Validation (e.g., check if email is already in use)
        // 2. Hashing the password (CRITICAL in a real application)
        
        // For now, we save directly:
        return userRepository.save(user);
    }
}