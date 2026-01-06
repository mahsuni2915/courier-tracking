package com.one.distance.repository;

import com.one.distance.entity.CourierDistance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourierDistanceRepository
        extends JpaRepository<CourierDistance, String> {
}