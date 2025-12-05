package com.example.farmc.user.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.farmc.user.model.User;

public interface UserRepository extends MongoRepository<User, String> {
    
    // Custom query method
    Optional<User> findByEmail(String email);
    
}