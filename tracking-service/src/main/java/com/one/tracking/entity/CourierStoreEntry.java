package com.one.tracking.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "courier_store_entries",
       indexes = {
           @Index(name = "idx_courier_store_entered", columnList = "courierId,storeId,enteredAt")
       })
public class CourierStoreEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String courierId;
    @Column(nullable = false)
    private String eventId;

    @Column(nullable = false)
    private String storeId;

    @Column(nullable = false)
    private String storeName;

    private double courierLat;
    private double courierLng;

    @Column(nullable = false)
    private Instant enteredAt;

    protected CourierStoreEntry() {}

    public CourierStoreEntry(String eventId, String courierId, String storeId, String storeName,
                             double courierLat, double courierLng, Instant enteredAt) {
        this.eventId=eventId;
        this.courierId = courierId;
        this.storeId = storeId;
        this.storeName = storeName;
        this.courierLat = courierLat;
        this.courierLng = courierLng;
        this.enteredAt = enteredAt;
    }

    public String getId() { return id; }
}