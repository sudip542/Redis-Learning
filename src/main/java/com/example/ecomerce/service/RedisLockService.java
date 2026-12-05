package com.example.ecomerce.service;

import java.time.Duration;
import java.util.UUID;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

@Service
public class RedisLockService {

    private final StringRedisTemplate redisTemplate;

    private static final String RELEASE_LOCK_SCRIPT = """
            if redis.call("GET", KEYS[1]) == ARGV[1] then
                return redis.call("DEL", KEYS[1])
            else
                return 0
            end
            """;

    public RedisLockService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // Acquire lock
    public String acquireLock(Long productId) {

        String lockKey = "product:" + productId + ":lock";

        String lockValue = UUID.randomUUID().toString();

        Boolean acquired = redisTemplate.opsForValue()
                .setIfAbsent(
                        lockKey,
                        lockValue,
                        Duration.ofSeconds(30)
                );

        return Boolean.TRUE.equals(acquired) ? lockValue : null;
    }

    // Release lock safely
    public boolean releaseLock(Long productId, String lockValue) {

        String lockKey = "product:" + productId + ":lock";

        DefaultRedisScript<Long> script =
                new DefaultRedisScript<>();

        script.setScriptText(RELEASE_LOCK_SCRIPT);
        script.setResultType(Long.class);

        Long result = redisTemplate.execute(
                script,
                java.util.Collections.singletonList(lockKey),
                lockValue
        );

        return Long.valueOf(1).equals(result);
    }
}