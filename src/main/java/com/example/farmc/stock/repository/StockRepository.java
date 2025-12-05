package com.example.farmc.stock.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.farmc.stock.model.Stock;

// This should be an interface, not a class!
public interface StockRepository extends MongoRepository<Stock, String> {
    Optional<Stock> findByName(String name);
}
