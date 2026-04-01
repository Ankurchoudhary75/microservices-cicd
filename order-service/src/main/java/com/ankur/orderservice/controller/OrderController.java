package com.ankur.orderservice.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @GetMapping
    public List<String> getOrders() {
        return List.of("Order1", "Order2", "Order3");
    }

    @GetMapping("/health")
    public String health() {
        return "ORDER SERVICE UP";
    }
}