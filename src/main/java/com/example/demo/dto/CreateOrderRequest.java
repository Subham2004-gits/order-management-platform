package com.example.demo.dto;

public class CreateOrderRequest {

    private String orderNumber;
    private String status;

    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
