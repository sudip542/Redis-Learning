package com.example.ecomerce.controller;

import java.util.List;

import org.springframework.data.redis.connection.stream.MapRecord;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecomerce.service.OrderStreamConsumer;
import com.example.ecomerce.service.OrderStreamPublisher;

@RestController
@RequestMapping("/api/streams")
public class OrderStreamController {

    private final OrderStreamPublisher publisher;
    private final OrderStreamConsumer consumer;

    public OrderStreamController(
            OrderStreamPublisher publisher,
            OrderStreamConsumer consumer) {
        this.publisher = publisher;
        this.consumer = consumer;
    }

    @PostMapping("/publish")
    public String publish() {

        return publisher.publishOrder(101L, "CREATED");
    }

    @GetMapping("/read")
    public List<MapRecord<String, String, String>> read() {

        return consumer.readOrders();
    }
}