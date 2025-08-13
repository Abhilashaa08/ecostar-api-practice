package com.example.ecostar.controller;

import com.example.ecostar.model.CreateOrderRequest;
import com.example.ecostar.model.OrderDto;
import com.example.ecostar.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service){ this.service = service; }

    @PostMapping
    public ResponseEntity<OrderDto> create(@Valid @RequestBody CreateOrderRequest req){
        OrderDto dto = service.createOrder(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDto> getOne(@PathVariable String orderId){
        return ResponseEntity.ok(service.getOrder(orderId));
    }
}
