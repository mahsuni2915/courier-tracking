package com.one.ingestion.event;

import java.time.Instant;
import java.util.UUID;

public record CourierLocationEvent(
        String eventId,
        String courierId,
        double lat,
        double lng,
        Instant timestamp
) {
    public static CourierLocationEvent create(String courierId, double lat, double lng, String timestamp) {
        return new CourierLocationEvent(
                UUID.randomUUID().toString(),
                courierId,
                lat,
                lng,
                Instant.parse(timestamp)
        );
    }
}
