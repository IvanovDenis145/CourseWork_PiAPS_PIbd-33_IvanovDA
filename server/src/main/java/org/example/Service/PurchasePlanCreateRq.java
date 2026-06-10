package org.example.Service;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.Entities.Types.Status;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record PurchasePlanCreateRq(
        @NotBlank String planName,
        @NotNull LocalDate date,
        @NotNull Status status,
        String comments,
        @NotNull UUID providerId,
        @NotNull List<RequestItem> requests
) {
    public record RequestItem(@NotNull UUID requestId, @Min(1) int quantity) {}
}