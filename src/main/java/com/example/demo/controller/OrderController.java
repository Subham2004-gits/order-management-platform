package com.example.demo.controller;

import com.example.demo.dto.CreateOrderRequest;
import com.example.demo.dto.OrderResponse;
import com.example.demo.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse createOrder(@RequestBody CreateOrderRequest request) {
        return service.createOrder(request);
    }

    // READ by ID
    @GetMapping("/{id}")
    public OrderResponse getOrder(@PathVariable Long id) {
        return service.getOrderById(id);
    }

    // READ all
    @GetMapping
    public List<OrderResponse> getAllOrders() {
        return service.getAllOrders();
    }

    // UPDATE
    @PutMapping("/{id}")
    public OrderResponse updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return service.updateOrderStatus(id, status);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOrder(@PathVariable Long id) {
        service.deleteOrder(id);
    }
}
