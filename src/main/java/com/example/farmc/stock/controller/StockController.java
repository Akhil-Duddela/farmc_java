package com.example.farmc.stock.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.farmc.stock.dto.StockUpdateRequest;
import com.example.farmc.stock.enums.UpdateReason;
import com.example.farmc.stock.model.Stock;
import com.example.farmc.stock.service.StockService;

@RestController
@RequestMapping("/api/v1/stock") // Base URL for all user endpoints

public class StockController {

    private final StockService stockService;

    @Autowired
    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    @GetMapping("/getAllStock") // GET /api/v1/users
    public ResponseEntity<List<Stock>> getAllStock() {
        List<Stock> stocks = stockService.findAllStock();
        return ResponseEntity.ok(stocks);
    }

    @GetMapping("/{id}") // GET /api/v1/users/{id}
    public ResponseEntity<Stock> getStockById(@PathVariable String id) {
        Stock stock = stockService.findStockById(id);
        return ResponseEntity.ok(stock);
    }

    @PostMapping("/createStock") // POST /api/v1/users
    public ResponseEntity<Stock> createStock(@RequestBody Stock stock) {
        System.out.println(stock);
        
        Stock createdStock = stockService.saveStock(stock);
        return new ResponseEntity<>(createdStock, HttpStatus.CREATED);
    }
    @PutMapping("/updateStock")
    public ResponseEntity<Stock> updateStock(@RequestBody StockUpdateRequest request) {
        Stock updatedStock = request.getStock();
        UpdateReason reason = request.getReason();
        

        if (updatedStock.getId() == null) {
            throw new IllegalArgumentException("Stock ID cannot be null for update.");
        }

        Stock result = stockService.updateStock(updatedStock, reason);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
    
    @DeleteMapping("/deleteStock/{id}")
    public ResponseEntity<Stock> deleteStock(@PathVariable String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Stock ID cannot be null or empty for delete.");
        }

        Stock result = stockService.deleteStockById(id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }


}   