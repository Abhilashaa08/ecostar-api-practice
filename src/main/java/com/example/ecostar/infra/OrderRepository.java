package com.example.ecostar.infra;

import com.example.ecostar.model.OrderRecord;
import java.util.Optional;

public interface OrderRepository {
    void save(OrderRecord rec);
    Optional<OrderRecord> findById(String orderId);
}
