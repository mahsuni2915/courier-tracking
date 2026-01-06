package com.one.tracking.consumer;

import com.one.tracking.event.CourierLocationEvent;
import com.one.tracking.service.EntryDetectionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
@Component
public class LocationEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(LocationEventConsumer.class);

    private final ObjectMapper objectMapper;
    private final EntryDetectionService entryService;

    public LocationEventConsumer(ObjectMapper objectMapper, EntryDetectionService entryService) {
        this.objectMapper = objectMapper;
        this.entryService = entryService;
    }

    @KafkaListener(topics = "courier.location.received", groupId = "tracking-group-v1")
    public void consume(String payload) {
        try {
            if (payload == null || payload.isBlank()) {
                log.warn("Tracking empty payload received -> ignore");
                return;
            }
            CourierLocationEvent event =
                    objectMapper.readValue(payload, CourierLocationEvent.class);

            entryService.onCourierLocation(event.eventId(),event.courierId(), event.lat(), event.lng(), event.timestamp());

        } catch (Exception e) {
            log.error("TRACKING consume failed. payload={}", payload, e);
            throw new RuntimeException("tracking consume failed", e);
        }
    }
}
