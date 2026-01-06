package com.one.tracking.event;


import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;

public record CourierLocationEvent(
        @JsonProperty("eventId") String eventId,
        @JsonProperty("courierId") String courierId,
        @JsonProperty("lat") double lat,
        @JsonProperty("lng") double lng,
        @JsonProperty("timestamp") Instant timestamp
) {}