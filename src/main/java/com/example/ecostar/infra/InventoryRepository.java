package com.example.ecostar.infra;

public interface InventoryRepository {
    boolean decrementIfEnough(String sku, int qty);
}
