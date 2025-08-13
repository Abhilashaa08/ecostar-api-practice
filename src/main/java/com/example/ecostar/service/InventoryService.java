package com.example.ecostar.service;

import com.example.ecostar.infra.InventoryRepository;
import com.example.ecostar.model.ReservationResult;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {
    private final InventoryRepository repo;

    public InventoryService(InventoryRepository repo){ this.repo = repo; }

    public ReservationResult reserve(String sku, int qty){
        boolean ok = repo.decrementIfEnough(sku, qty);
        if (ok) return new ReservationResult(true, "RESERVED");
        return new ReservationResult(false, "INSUFFICIENT_STOCK");
    }
}
