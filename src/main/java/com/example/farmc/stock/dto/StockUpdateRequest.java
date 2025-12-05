package com.example.farmc.stock.dto;

import com.example.farmc.stock.enums.UpdateReason;
import com.example.farmc.stock.model.Stock;

public class StockUpdateRequest {
    private Stock stock;
    private UpdateReason reason;

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public UpdateReason getReason() {
        return reason;
    }

    public void setReason(UpdateReason reason) {
        this.reason = reason;
    }
}
