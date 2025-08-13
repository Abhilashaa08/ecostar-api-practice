package com.example.ecostar.infra;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryInventoryRepository implements InventoryRepository {
    private final Map<String, Integer> available = new ConcurrentHashMap<>();

    @PostConstruct
    void seed(){
        available.put("SKU-123", 10);
        available.put("SKU-ABC", 5);
    }

    @Override
    public synchronized boolean decrementIfEnough(String sku, int qty){
        int have = available.getOrDefault(sku, 0);
        if (have >= qty){
            available.put(sku, have - qty);
            return true;
        }
        return false;
    }
}
