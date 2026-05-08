package org.example.Service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.Entities.Types.Status;
import java.time.LocalDate;
import java.util.UUID;

public record PurchasePlanRq(
        @NotBlank String planName,
        @NotNull LocalDate date,
        @NotNull Float price,
        @NotNull Status status,
        String comments,
        @NotNull UUID providerId
) {}
