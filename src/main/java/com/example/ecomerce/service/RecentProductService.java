package com.example.ecomerce.service;

import java.util.List;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RecentProductService {

    private final StringRedisTemplate redisTemplate;

    public RecentProductService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // Add recently viewed product
    public void addRecentProduct(Long userId, Long productId) {

        String key = "recent:products:" + userId;

        redisTemplate.opsForList()
                .leftPush(key, productId.toString());

        // Keep only the latest 5 products
        redisTemplate.opsForList().trim(key, 0, 4);
    }

    // Get recently viewed products
    public List<String> getRecentProducts(Long userId) {

        String key = "recent:products:" + userId;

        return redisTemplate.opsForList()
                .range(key, 0, -1);
    }

    // Remove oldest/rightmost product
    public String removeOldestProduct(Long userId) {

        String key = "recent:products:" + userId;

        return redisTemplate.opsForList().rightPop(key);
    }

    // Get total products
    public Long getRecentProductCount(Long userId) {

        String key = "recent:products:" + userId;

        return redisTemplate.opsForList().size(key);
    }

    // Clear recent products
    public void clearRecentProducts(Long userId) {

        String key = "recent:products:" + userId;

        redisTemplate.delete(key);
    }
}