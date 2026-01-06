package com.one.tracking.service;

import com.one.tracking.entity.Store;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

@Service
public class TrackingService {

    private static final double MAX_DISTANCE_METERS = 100.0;
    private static final long MAX_AGE_SECONDS = 60;

    private final StoreRepo storeRepo;
    private final CourierLastLocationStore courierLocs;

    public TrackingService(StoreRepo storeRepo, CourierLastLocationStore courierLocs) {
        this.storeRepo = storeRepo;
        this.courierLocs = courierLocs;
    }

    public List<Store> findNearbyStores(String courierId) {
        var last = courierLocs.get(courierId);
        if (last == null) return List.of();

        Instant lastTs = parseInstantSafe(last.timestamp());
        if (lastTs == null) return List.of(); // timestamp bozuksa stale say

        if (Duration.between(lastTs, Instant.now()).getSeconds() > MAX_AGE_SECONDS) {
            return List.of();
        }

        return storeRepo.all().stream()
                .filter(store -> GeoDistance.haversineMeters(last.lat(), last.lng(), store.lat(), store.lng()) <= MAX_DISTANCE_METERS)
                .toList();
    }

    private Instant parseInstantSafe(String ts) {
        try {
            return Instant.parse(ts); // "2026-01-04T10:15:30Z"
        } catch (Exception e) {
            return null;
        }
    }
}
