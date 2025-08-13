package com.example.ecostar.service.v2;

import com.example.ecostar.entity.OrderEntity;
import com.example.ecostar.exception.NotFoundException;
import com.example.ecostar.mapper.OrderMapper;
import com.example.ecostar.model.CreateOrderRequest;
import com.example.ecostar.model.OrderDto;
import com.example.ecostar.repositoryjpa.OrderJpaRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderV2Service {
    private final OrderJpaRepository repo;

    public OrderV2Service(OrderJpaRepository repo) {
        this.repo = repo;
    }

    public OrderDto create(CreateOrderRequest req) {
        OrderEntity e = OrderMapper.toEntity(req);
        e = repo.save(e);
        return OrderMapper.toDto(e);
    }

    public OrderDto get(Long id) {
        OrderEntity e = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Order not found"));
        return OrderMapper.toDto(e);
    }

    public Page<OrderDto> list(String customerId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        Page<OrderEntity> p = (customerId == null || customerId.isBlank())
                ? repo.findAll(pageable)
                : repo.findByCustomerId(customerId, pageable);
        return p.map(OrderMapper::toDto);
    }
}
