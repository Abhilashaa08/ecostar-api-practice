package com.example.ecostar.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.DecimalMax;

public record CreateOrderRequest(
        @NotBlank(message = "customer id is required") String customerId,
        @Positive(message = "amount must be > than 0")
        @DecimalMax(value = "10000.0", inclusive = true, message = "amount must be <= 10000") double amount )
 {}
