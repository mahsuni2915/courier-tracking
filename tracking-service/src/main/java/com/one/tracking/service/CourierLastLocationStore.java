package com.one.tracking.service;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class CourierLastLocationStore {

    public record LastLoc(double lat, double lng, String timestamp) {}

    private final Map<String, LastLoc> last = new ConcurrentHashMap<>();

    public LastLoc get(String courierId) {
        return last.get(courierId);
    }

}
