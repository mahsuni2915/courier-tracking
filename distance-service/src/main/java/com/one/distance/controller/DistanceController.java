package com.one.distance.controller;

import com.one.distance.service.CourierDistanceService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/couriers")
public class DistanceController {

    private final CourierDistanceService service;

    public DistanceController(CourierDistanceService service) {
        this.service = service;
    }

    @GetMapping("/{courierId}/distance")
    public Double getTotalDistance(@PathVariable String courierId) {
        return service.getTotalTravelDistance(courierId);
    }
    }