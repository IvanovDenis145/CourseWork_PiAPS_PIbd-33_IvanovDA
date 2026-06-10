package org.example.Service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record TenderRq(
        @NotBlank String tenderName,
        @NotNull List<ProviderParticipation> providers
) {
    public record ProviderParticipation(@NotNull UUID providerId, @NotNull LocalDate participationDate) {}
}