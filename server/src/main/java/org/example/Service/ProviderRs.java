package org.example.Service;

import org.example.Entities.ProviderEntity;
import org.example.Entities.Types.Product_Type;
import java.util.UUID;

public record ProviderRs(
        UUID id,
        String providerName,
        String avatar,
        Double averageEstimation,
        Product_Type productType
) {
    public static ProviderRs from(ProviderEntity entity) {
        return new ProviderRs(
                entity.getId(),
                entity.getProviderName(),
                entity.getAvatar(),
                entity.getAverageEstimation(),
                entity.getProductType()
        );
    }
}
