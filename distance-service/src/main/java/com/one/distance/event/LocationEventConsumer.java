package com.one.distance.event;

import com.one.distance.service.CourierDistanceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.Instant;

@Component
public class LocationEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(LocationEventConsumer.class);

    private final ObjectMapper objectMapper;
    private final CourierDistanceService distanceService;

    public LocationEventConsumer(ObjectMapper objectMapper, CourierDistanceService distanceService) {
        this.objectMapper = objectMapper;
        this.distanceService = distanceService;
    }

    @KafkaListener(topics = "courier.location.received", groupId = "distance-group-v1")
    public void consume(String payload) {
        try {
            if (payload == null || payload.isBlank()) {
                log.warn("DISTANCE empty payload received -> ignore");
                return;
            }
            CourierLocationEvent event =
                    objectMapper.readValue(payload, CourierLocationEvent.class);

            Instant ts = parseInstant(event.timestamp());

            distanceService.updateDistance(
                    event.eventId(),
                    event.courierId(),
                    event.lat(),
                    event.lng(),
                    ts
            );

        } catch (Exception e) {
            log.error("DISTANCE consume failed. payload={}", payload, e);
            throw new RuntimeException("distance consume failed", e);
        }
    }

    private Instant parseInstant(String ts) {
        try { return Instant.parse(ts); } catch (Exception ignored) {}
        try { return Instant.ofEpochSecond((long) Double.parseDouble(ts)); } catch (Exception ignored) {}
        return Instant.now();
    }
}