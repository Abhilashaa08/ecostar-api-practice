package com.example.ecostar.model;

import java.time.Instant;

public class OrderRecord {
    private String orderId;
    private String customerId;
    private String status;   // CREATED, RESERVED, SHIPPED, etc.
    private double amount;
    private Instant createdAt;

    public String getOrderId(){ return orderId; }
    public void setOrderId(String orderId){ this.orderId = orderId; }

    public String getCustomerId(){ return customerId; }
    public void setCustomerId(String customerId){ this.customerId = customerId; }

    public String getStatus(){ return status; }
    public void setStatus(String status){ this.status = status; }

    public double getAmount(){ return amount; }
    public void setAmount(double amount){ this.amount = amount; }

    public Instant getCreatedAt(){ return createdAt; }
    public void setCreatedAt(Instant createdAt){ this.createdAt = createdAt; }
}
