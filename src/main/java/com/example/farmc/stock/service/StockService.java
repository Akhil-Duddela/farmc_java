package com.example.farmc.stock.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.farmc.exception.ResourceNotFoundException;
import com.example.farmc.stock.enums.UpdateReason;
import com.example.farmc.stock.model.Stock;
import com.example.farmc.stock.repository.StockRepository;

@Service
public class StockService {
    private final StockRepository stockRepository;

    @Autowired // Dependency Injection
    public StockService(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    public List<Stock> findAllStock() {
        return stockRepository.findAll()
                            .stream()
                            .filter(Stock::isActive) 
                            .collect(Collectors.toList());
    }


    public Stock findStockById(String id) {
        return stockRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Stock not found with ID: " + id));
    }

    public Stock deleteStockById(String id) {
        Stock existingStock = stockRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Stock not found with ID: " + id));

        existingStock.setActive(false);

        return stockRepository.save(existingStock); 
    }



    public Stock saveStock(Stock stock) {
        return stockRepository.save(stock);
    }

    public Stock updateStock( Stock updatedStock, UpdateReason reason) {
        
    Stock existingStock = stockRepository.findById(updatedStock.getId())
        .orElseThrow(() -> new ResourceNotFoundException("Stock not found with ID: " + updatedStock.getId()));
        
    switch (reason) {
        case SOLD_QUANTITY:
            existingStock.setSoldQuantity(existingStock.getSoldQuantity() + updatedStock.getDamagedQuantity());
            break;

        case DAMAGED_QUANTITY:
            existingStock.setDamagedQuantity(existingStock.getDamagedQuantity() + updatedStock.getDamagedQuantity());
            break;

        case OTHERS:
            existingStock.setUserId(updatedStock.getUserId());
            existingStock.setName(updatedStock.getName());
            existingStock.setType(updatedStock.getType());
            existingStock.setUnit(updatedStock.getUnit());
            existingStock.setImageUrl(updatedStock.getImageUrl());
            existingStock.setDaysOld(updatedStock.getDaysOld());
            existingStock.setTargetDays(updatedStock.getTargetDays());
            existingStock.setTargetWeight(updatedStock.getTargetWeight());
            existingStock.setPricePerUnit(updatedStock.getPricePerUnit());
            existingStock.setTotalValue(updatedStock.getTotalValue());
            break;
    }

    return stockRepository.save(existingStock);
}

}
