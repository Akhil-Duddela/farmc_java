package com.example.farmc.stock.model;

import java.time.Instant;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.Data;

@Data
@Document(collection = "stock")
public class Stock {
    @Id
    private String id;
    private String userId;
    private String name;
    private String type;
    private String unit; 
    private String imageUrl;
    private double quantity;
    private double daysOld;
    private double targetDays;
    private double targetWeight;
    private double soldQuantity;
    private double damagedQuantity;
    private double pricePerUnit;
    private double totalValue;
    private boolean active = true; 
    @CreatedDate
    @Field("created_at")
    private Instant createdAt;

    @LastModifiedDate
    @Field("updated_at")
    private Instant updatedAt;
}