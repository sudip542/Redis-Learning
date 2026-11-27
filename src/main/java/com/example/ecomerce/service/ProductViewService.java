package com.example.ecomerce.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProductViewService {

    private final StringRedisTemplate redisTemplate;

    public ProductViewService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public Long incrementView(Long productId) {

        String key = "product:views:" + productId;

        return redisTemplate.opsForValue().increment(key);
    }

    public Long getViews(Long productId) {

        String key = "product:views:" + productId;

        Object value = redisTemplate.opsForValue().get(key);

        return value == null ? 0L : Long.valueOf(value.toString());
    }
}