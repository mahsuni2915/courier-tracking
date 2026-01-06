package com.one.ingestion.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LocationRequest(
        @NotBlank String courierId,
        @NotNull Double lat,
        @NotNull Double lng,
        @NotBlank String timestamp
) {}
