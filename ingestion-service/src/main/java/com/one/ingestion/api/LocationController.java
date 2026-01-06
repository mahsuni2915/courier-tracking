package com.one.ingestion.api;

import com.one.ingestion.service.LocationIngestionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/locations")
@Tag(name = "Locations", description = "Ingest courier locations")
public class LocationController {

    private final LocationIngestionService ingestionService;

    public LocationController(LocationIngestionService ingestionService) {
        this.ingestionService = ingestionService;
    }

    @Operation(summary = "Ingest courier location",
            description = "Accepts a courier location update and publishes an event to Kafka topic courier.location.received.")
    @PostMapping
    public ResponseEntity<Void> ingest(@Valid @RequestBody LocationRequest request) {
        ingestionService.ingest(request);
        return ResponseEntity.ok().build();
    }
}
