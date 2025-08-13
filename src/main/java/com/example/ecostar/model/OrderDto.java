package com.example.ecostar.model;

public record OrderDto(String orderId, String status, double amount, String statusReason) {}
