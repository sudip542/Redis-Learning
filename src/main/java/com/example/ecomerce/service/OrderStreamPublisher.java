package com.example.ecomerce.service;

import java.util.Map;

import org.springframework.data.redis.connection.stream.MapRecord;
import org.springframework.data.redis.connection.stream.StreamRecords;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderStreamPublisher {

    private static final String STREAM_KEY = "order-events";

    private final StringRedisTemplate redisTemplate;

    public OrderStreamPublisher(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public String publishOrder(Long orderId, String status) {

        Map<String, String> event = Map.of(
                "orderId", orderId.toString(),
                "status", status
        );

        MapRecord<String, String, String> record =
                StreamRecords.newRecord()
                        .ofMap(event)
                        .withStreamKey(STREAM_KEY);

        return redisTemplate.opsForStream()
                .add(record)
                .getValue();
    }
}