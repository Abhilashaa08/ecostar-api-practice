package com.example.ecostar.mapper;

import com.example.ecostar.entity.OrderEntity;
import com.example.ecostar.model.CreateOrderRequest;
import com.example.ecostar.model.OrderDto;

import java.time.Instant;

public final class OrderMapper {
    private OrderMapper() {}

    // Request DTO -> Entity (defaults filled by server)
    public static OrderEntity toEntity(CreateOrderRequest req) {
        OrderEntity e = new OrderEntity();
        e.setCustomerId(req.customerId());
        e.setAmount(req.amount());
        e.setStatus("CREATED");      // default for new order
        e.setCreatedAt(Instant.now());
        return e;
    }

    // Entity -> Response DTO (stringify id to reuse existing OrderDto)
    public static OrderDto toDto(OrderEntity e) {
        String idAsString = (e.getId() == null) ? null : e.getId().toString();
        return new OrderDto(idAsString, e.getStatus(), e.getAmount(), "NEW_ORDER");
    }
}
