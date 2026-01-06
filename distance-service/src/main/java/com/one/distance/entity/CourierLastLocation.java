package com.one.distance.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "courier_last_locations")
public class CourierLastLocation {

    @Id
    @Column(nullable = false)
    private String courierId;

    private double lat;
    private double lng;

    @Column(nullable = false)
    private Instant ts;

    protected CourierLastLocation() {}

    public CourierLastLocation(String courierId, double lat, double lng, Instant ts) {
        this.courierId = courierId;
        this.lat = lat;
        this.lng = lng;
        this.ts = ts;
    }

    public String getCourierId() {
        return courierId;
    }

    public double getLat() {
        return lat;
    }

    public double getLng() {
        return lng;
    }

    public Instant getTs() {
        return ts;
    }

    public void update(double lat, double lng, Instant ts) {
        this.lat = lat;
        this.lng = lng;
        this.ts = ts;
    }
}