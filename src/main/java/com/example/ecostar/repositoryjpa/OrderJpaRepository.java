package com.example.ecostar.repositoryjpa;

import com.example.ecostar.entity.OrderEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderJpaRepository extends JpaRepository<OrderEntity, Long> {
    Page<OrderEntity> findByCustomerId(String customerId, Pageable pageable);
}
