package com.example.ecomerce.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecomerce.service.OrderPublisherService;

@RestController
@RequestMapping("/api/orders")
public class OrderEventController {

    private final OrderPublisherService publisherService;

    public OrderEventController(OrderPublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @PostMapping("/publish")
    public String publishOrder() {

        Long subscribers = publisherService.publishOrderEvent(
                "Order 101 confirmed"
        );

        return "Message published. Subscribers received: " + subscribers;
    }
}