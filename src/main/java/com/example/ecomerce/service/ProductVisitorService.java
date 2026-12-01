package com.example.ecomerce.service;

import java.util.Set;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProductVisitorService {

    private final StringRedisTemplate redisTemplate;

    public ProductVisitorService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // Add a unique visitor
    public Long addVisitor(Long productId, Long userId) {

        String key = "product:" + productId + ":visitors";

        return redisTemplate.opsForSet()
                .add(key, userId.toString());
    }

    // Get all unique visitors
    public Set<String> getVisitors(Long productId) {

        String key = "product:" + productId + ":visitors";

        return redisTemplate.opsForSet().members(key);
    }

    // Check whether visitor exists
    public Boolean hasVisited(Long productId, Long userId) {

        String key = "product:" + productId + ":visitors";

        return redisTemplate.opsForSet()
                .isMember(key, userId.toString());
    }

    // Remove visitor
    public Long removeVisitor(Long productId, Long userId) {

        String key = "product:" + productId + ":visitors";

        return redisTemplate.opsForSet()
                .remove(key, userId.toString());
    }

    // Count unique visitors
    public Long getVisitorCount(Long productId) {

        String key = "product:" + productId + ":visitors";

        return redisTemplate.opsForSet().size(key);
    }
}