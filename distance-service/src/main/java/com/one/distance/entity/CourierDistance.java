package com.one.distance.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "courier_distances")
public class CourierDistance {

    @Id
    @Column(nullable = false)
    private String courierId;

    @Column(nullable = false)
    private double totalMeters;

    protected CourierDistance() {}

    public CourierDistance(String courierId, double totalMeters) {
        this.courierId = courierId;
        this.totalMeters = totalMeters;
    }

    public String getCourierId() {
        return courierId;
    }

    public double getTotalMeters() {
        return totalMeters;
    }

    public void addMeters(double meters) {
        this.totalMeters += meters;
    }
}