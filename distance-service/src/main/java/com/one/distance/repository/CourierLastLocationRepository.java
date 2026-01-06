package com.one.distance.repository;

import com.one.distance.entity.CourierLastLocation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourierLastLocationRepository
        extends JpaRepository<CourierLastLocation, String> {
}