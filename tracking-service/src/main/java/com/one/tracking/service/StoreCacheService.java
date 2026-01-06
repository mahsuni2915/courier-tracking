package com.one.tracking.service;


import com.one.tracking.entity.Store;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class StoreCacheService {

    private static final String KEY_PREFIX = "store:";

    private final StringRedisTemplate redis;
    private final ObjectMapper objectMapper;

    public StoreCacheService(StringRedisTemplate redis, ObjectMapper objectMapper) {
        this.redis = redis;
        this.objectMapper = objectMapper;
    }

    public void put(Store store) {
        String key = KEY_PREFIX + store.storeId();
        try {
            String value = objectMapper.writeValueAsString(store);
            redis.opsForValue().set(key, value);
        } catch (Exception e) {
            throw new RuntimeException("Failed to cache store " + store.storeId(), e);
        }
    }
    public List<Store> getAll() {
        Set<String> keys = redis.keys(KEY_PREFIX + "*");
        if (keys == null || keys.isEmpty()) return List.of();

        List<Store> stores = new ArrayList<>();
        for (String key : keys) {
            String json = redis.opsForValue().get(key);
            if (json != null) {
                try {
                    stores.add(objectMapper.readValue(json, Store.class));
                } catch (Exception ignored) {}
            }
        }
        return stores;
    }
}