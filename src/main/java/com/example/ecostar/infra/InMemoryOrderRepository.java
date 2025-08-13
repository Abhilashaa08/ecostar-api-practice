package com.example.ecostar.infra;

import com.example.ecostar.model.OrderRecord;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryOrderRepository implements OrderRepository {
    private final Map<String, OrderRecord> store = new ConcurrentHashMap<>();

    @Override public void save(OrderRecord rec){ store.put(rec.getOrderId(), rec); }
    @Override public Optional<OrderRecord> findById(String id){ return Optional.ofNullable(store.get(id)); }
}
