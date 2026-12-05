package com.example.ecomerce.service;

import java.util.List;

import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisPipelineService {

    private final StringRedisTemplate redisTemplate;

    public RedisPipelineService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public List<Object> saveProducts() {

        return redisTemplate.executePipelined(
                (RedisCallback<Object>) connection -> {

                    connection.stringCommands().set(
                            "product:1:name".getBytes(),
                            "Laptop".getBytes()
                    );

                    connection.stringCommands().set(
                            "product:1:price".getBytes(),
                            "55000".getBytes()
                    );

                    connection.stringCommands().set(
                            "product:1:quantity".getBytes(),
                            "10".getBytes()
                    );

                    connection.stringCommands().set(
                            "product:2:name".getBytes(),
                            "Mobile".getBytes()
                    );

                    connection.stringCommands().set(
                            "product:2:price".getBytes(),
                            "25000".getBytes()
                    );

                    return null;
                }
        );
    }
}