package com.example.ecomerce.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderPublisherService {

    private final StringRedisTemplate redisTemplate;

    public OrderPublisherService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public Long publishOrderEvent(String message) {

        return redisTemplate.convertAndSend(
                "order-events",
                message
        );
    }
}