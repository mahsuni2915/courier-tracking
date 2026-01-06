package com.one.tracking.repostitory;

import com.one.tracking.entity.CourierStoreEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourierStoreEntryRepository extends JpaRepository<CourierStoreEntry, String> {}