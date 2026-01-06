package com.one.tracking.bootstrap;


import com.one.tracking.entity.Store;
import com.one.tracking.service.StoreCacheService;
import org.springframework.core.io.ClassPathResource;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

@Component
public class StoreRefreshJob {

    private final ObjectMapper objectMapper;
    private final StoreCacheService storeCache;

    public StoreRefreshJob(ObjectMapper objectMapper, StoreCacheService storeCache) {
        this.objectMapper = objectMapper;
        this.storeCache = storeCache;
    }

    // Her gün 03:00'te (Türkiye saati). İstersen saati değiştiririz.
    @Scheduled(cron = "0 0 3 * * *", zone = "Europe/Istanbul")
    public void refreshDaily() throws Exception {
        refreshNow();
    }


    public int refreshNow() {
        try (InputStream in = new ClassPathResource("stores.json").getInputStream()) {
            Store[] stores = objectMapper.readValue(in, Store[].class);

            int written = 0;
            for (Store s : stores) {
                if (s.storeId() == null || s.storeId().isBlank()) continue;
                storeCache.put(s);
                written++;
            }
            return written;

        } catch (Exception e) {
            throw new RuntimeException("Store refresh failed: " + e.getMessage(), e);
        }
    }
}