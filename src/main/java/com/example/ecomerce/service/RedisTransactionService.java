package com.example.ecomerce.service;

import java.util.List;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisTransactionService {

    private final StringRedisTemplate redisTemplate;

    public RedisTransactionService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public List<Object> updateProductData(Long productId) {

        String nameKey = "product:" + productId + ":name";
        String priceKey = "product:" + productId + ":price";
        String stockKey = "product:" + productId + ":stock";

        return redisTemplate.execute(session -> {

            session.multi();

            session.stringCommands().set(
                    nameKey.getBytes(),
                    "Laptop".getBytes()
            );

            session.stringCommands().set(
                    priceKey.getBytes(),
                    "55000".getBytes()
            );

            session.stringCommands().set(
                    stockKey.getBytes(),
                    "10".getBytes()
            );

            return session.exec();

        });
    }
}