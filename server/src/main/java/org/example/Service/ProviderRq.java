package org.example.Service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.example.Entities.Types.ProductType;

public record ProviderRq(
        @NotBlank @Size(min = 2, max = 100) String providerName,
        String avatar,
        Double averageEstimation,
        @NotNull ProductType productType
) {}
