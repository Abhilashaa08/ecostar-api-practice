package com.example.ecostar.service;

import com.example.ecostar.exception.NotFoundException;
import com.example.ecostar.infra.EventPublisher;
import com.example.ecostar.infra.OrderRepository;
import com.example.ecostar.model.CreateOrderRequest;
import com.example.ecostar.model.OrderDto;
import com.example.ecostar.model.OrderRecord;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class OrderService {
    private final OrderRepository repo;
    private final EventPublisher events;

    public OrderService(OrderRepository repo, EventPublisher events) {
        this.repo = repo; this.events = events;
    }

    public OrderDto createOrder(CreateOrderRequest req){
        String id = UUID.randomUUID().toString();
        OrderRecord rec = new OrderRecord();
        rec.setOrderId(id);
        rec.setCustomerId(req.customerId());
        rec.setAmount(req.amount());
        rec.setStatus("CREATED");
        rec.setCreatedAt(Instant.now());
        repo.save(rec);

        events.publish("order.created", id, rec);

        return new OrderDto(rec.getOrderId(), rec.getStatus(), rec.getAmount(), "NEW_ORDER");
    }

    public OrderDto getOrder(String id){
        OrderRecord rec = repo.findById(id).orElseThrow(() -> new NotFoundException("Order not found"));
        return new OrderDto(rec.getOrderId(), rec.getStatus(), rec.getAmount(), "NEW_ORDER");
    }
}
