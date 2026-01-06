package com.one.tracking.service;

import com.one.tracking.entity.CourierStoreEntry;
import com.one.tracking.entity.Store;
import com.one.tracking.service.lock.EntryLockService;
import com.one.tracking.repostitory.CourierStoreEntryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
public class EntryDetectionService {

    private static final double RADIUS_METERS = 100.0;
    private static final Duration DEDUPE_TTL = Duration.ofSeconds(60);

    private static final Logger log =
            LoggerFactory.getLogger(EntryDetectionService.class);
    private final StoreCacheService storeCacheService;
    private final EntryLockService entryLockService;
    private final CourierStoreEntryRepository courierStoreEntryRepository;


    public EntryDetectionService(StoreCacheService storeCacheService,
                                 EntryLockService entryLockService,
                                 CourierStoreEntryRepository courierStoreEntryRepository) {
        this.storeCacheService = storeCacheService;
        this.entryLockService = entryLockService;
        this.courierStoreEntryRepository = courierStoreEntryRepository;
    }

    public void onCourierLocation(String eventId,String courierId, double lat, double lng, Instant ts) {
        for (Store s : storeCacheService.getAll()) {
            double meters = GeoDistance.haversineMeters(lat, lng, s.lat(), s.lng());

            if (meters <= RADIUS_METERS) {

                log.info(
                        "COURIER NEAR STORE | courierId={} storeId={} distance={}m",
                        courierId, s.storeId(), Math.round(meters)
                );

                boolean locked = entryLockService.tryAcquire(courierId, s.storeId(), DEDUPE_TTL);

                if (!locked) {
                    log.warn(
                            "ENTRY SKIPPED (LOCKED) | courierId={} storeId={} ttl={}s",
                            courierId, s.storeId(), DEDUPE_TTL.getSeconds()
                    );
                    continue;
                }

                courierStoreEntryRepository.save(new CourierStoreEntry(
                        eventId,
                        courierId,
                        s.storeId(),
                        s.name(),
                        lat,
                        lng,
                        ts
                ));

                log.info(
                        "ENTRY SAVED | courierId={} storeId={} eventId={}",
                        courierId, s.storeId(), eventId
                );
            }
        }
    }
}
