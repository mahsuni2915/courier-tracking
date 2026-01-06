package com.one.distance.service;


import com.one.distance.entity.CourierDistance;
import com.one.distance.entity.CourierLastLocation;
import com.one.distance.entity.ProcessedEvent;
import com.one.distance.repository.CourierDistanceRepository;
import com.one.distance.repository.CourierLastLocationRepository;
import com.one.distance.repository.ProcessedEventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class CourierDistanceService {

    private final CourierDistanceRepository courierDistanceRepository;
    private final CourierLastLocationRepository courierLastLocationRepository;
    private final ProcessedEventRepository processedEventRepository;

    public CourierDistanceService(CourierDistanceRepository courierDistanceRepository,
                                 CourierLastLocationRepository courierLastLocationRepository,
                                 ProcessedEventRepository processedEventRepository) {
        this.courierDistanceRepository = courierDistanceRepository;
        this.courierLastLocationRepository = courierLastLocationRepository;
        this.processedEventRepository = processedEventRepository;
    }

    @Transactional
    public boolean updateDistance(String eventId, String courierId, double lat, double lng, Instant ts) {
        if (processedEventRepository.existsById(eventId)) {
            return false;
        }

        processedEventRepository.save(new ProcessedEvent(eventId, Instant.now()));

        CourierLastLocation last = courierLastLocationRepository.findById(courierId).orElse(null);

        double addMeters = 0.0;
        if (last != null) {
            addMeters = GeoDistance.haversineMeters(last.getLat(), last.getLng(), lat, lng);
            last.update(lat, lng, ts);
        } else {
            last = new CourierLastLocation(courierId, lat, lng, ts);
        }
        courierLastLocationRepository.save(last);

        CourierDistance total = courierDistanceRepository.findById(courierId)
                .orElse(new CourierDistance(courierId, 0.0));

        total.addMeters(addMeters);
        courierDistanceRepository.save(total);

        return true;
    }

    public Double getTotalTravelDistance(String courierId) {
        return courierDistanceRepository.findById(courierId)
                .map(CourierDistance::getTotalMeters)
                .orElse(0.0);
    }
}
