package org.example.Service;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record EstimationRq(
        @NotNull @Min(1) @Max(5) int value,
        @NotNull UUID providerId,
        String comment
) {}
