package com.example.ecomerce.service;

import java.util.Set;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProductLeaderboardService {

    private final StringRedisTemplate redisTemplate;

    public ProductLeaderboardService(
            StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    private static final String KEY = "products:leaderboard";

    // Add or update product score
    public Boolean addProduct(Long productId, Double score) {

        return redisTemplate.opsForZSet()
                .add(KEY, productId.toString(), score);
    }

    // Increase product popularity
    public Double increasePopularity(Long productId, Double points) {

        return redisTemplate.opsForZSet()
                .incrementScore(KEY, productId.toString(), points);
    }

    // Get top 5 products
    public Set<String> getTopProducts() {

        return redisTemplate.opsForZSet()
                .reverseRange(KEY, 0, 4);
    }

    // Get product score
    public Double getProductScore(Long productId) {

        return redisTemplate.opsForZSet()
                .score(KEY, productId.toString());
    }

    // Get product rank (zero-based, highest score first)
    public Long getProductRank(Long productId) {

        return redisTemplate.opsForZSet()
                .reverseRank(KEY, productId.toString());
    }

    // Remove product
    public Long removeProduct(Long productId) {

        return redisTemplate.opsForZSet()
                .remove(KEY, productId.toString());
    }

    // Get total products
    public Long getTotalProducts() {

        return redisTemplate.opsForZSet().zCard(KEY);
    }
}