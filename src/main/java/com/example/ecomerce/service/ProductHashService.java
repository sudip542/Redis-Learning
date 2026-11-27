package com.example.ecomerce.service;

import java.util.Map;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProductHashService {

    private final StringRedisTemplate redisTemplate;

    public ProductHashService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // Store product fields
    public void saveProduct(Long id, String name,
                            String price, String quantity) {

        String key = "product:" + id;

        redisTemplate.opsForHash().put(key, "id", id.toString());
        redisTemplate.opsForHash().put(key, "name", name);
        redisTemplate.opsForHash().put(key, "price", price);
        redisTemplate.opsForHash().put(key, "quantity", quantity);
    }

    // Get all product fields
    public Map<Object, Object> getProduct(Long id) {

        String key = "product:" + id;

        return redisTemplate.opsForHash().entries(key);
    }

    // Get a specific field
    public Object getProductField(Long id, String field) {

        String key = "product:" + id;

        return redisTemplate.opsForHash().get(key, field);
    }

    // Update a specific field
    public void updateProductField(Long id, String field,
                                   String value) {

        String key = "product:" + id;

        redisTemplate.opsForHash().put(key, field, value);
    }

    // Delete a specific field
    public void deleteProductField(Long id, String field) {

        String key = "product:" + id;

        redisTemplate.opsForHash().delete(key, field);
    }
}