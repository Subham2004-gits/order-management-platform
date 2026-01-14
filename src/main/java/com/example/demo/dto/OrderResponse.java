package com.example.demo.dto;

import java.time.LocalDateTime;

public class OrderResponse {

    private Long id;
    private String orderNumber;
    private String status;
    private LocalDateTime createdAt;

    public OrderResponse(Long id, String orderNumber, String status, LocalDateTime createdAt) {
        this.id = id;
        this.orderNumber = orderNumber;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public String getOrderNumber() { return orderNumber; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}


/*
*/