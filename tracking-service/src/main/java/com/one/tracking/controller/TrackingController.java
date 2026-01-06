package com.one.tracking.controller;

import com.one.tracking.entity.Store;
import com.one.tracking.service.StoreRepo;
import com.one.tracking.service.TrackingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TrackingController {
    private final TrackingService trackingService;

    public TrackingController( TrackingService trackingService) {
        this.trackingService = trackingService;
    }
    @GetMapping("/couriers/{courierId}/nearby-stores")
    public List<Store> nearbyStores(@PathVariable String courierId) {
        return trackingService.findNearbyStores(courierId);
    }
}
