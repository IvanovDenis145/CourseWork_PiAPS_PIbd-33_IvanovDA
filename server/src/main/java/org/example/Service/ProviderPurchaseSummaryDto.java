package org.example.Service;

import java.util.UUID;

public record ProviderPurchaseSummaryDto(
        UUID providerId,
        String providerName,
        Long planCount,
        Double totalSum
) {}