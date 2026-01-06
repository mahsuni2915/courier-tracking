package com.one.tracking.service.lock;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class EntryLockService {

    private final StringRedisTemplate redis;

    public EntryLockService(StringRedisTemplate redis) {
        this.redis = redis;
    }

    public boolean tryAcquire(String courierId, String storeId, Duration ttl) {
        String key = "entrylock:" + courierId + ":" + storeId;
        Boolean ok = redis.opsForValue().setIfAbsent(key, "1", ttl);
        return Boolean.TRUE.equals(ok);
    }
}
