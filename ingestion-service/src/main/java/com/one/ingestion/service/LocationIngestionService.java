package com.one.ingestion.service;

import com.one.ingestion.api.LocationRequest;
import com.one.ingestion.event.CourierLocationEvent;
import com.one.ingestion.event.LocationEventProducer;
import org.springframework.stereotype.Service;


@Service
public class LocationIngestionService {

    private final LocationEventProducer producer;

    public LocationIngestionService(LocationEventProducer producer) {
        this.producer = producer;
    }

    public void ingest(LocationRequest req) {
        CourierLocationEvent event = CourierLocationEvent.create(
                req.courierId(),
                req.lat(),
                req.lng(),
                req.timestamp()
        );

        producer.publish(event);
    }
}
