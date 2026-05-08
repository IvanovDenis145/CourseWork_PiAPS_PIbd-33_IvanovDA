package org.example.Service;

import org.example.Entities.EstimationEntity;
import java.util.UUID;

public record EstimationRs(
        UUID id,
        int value,
        UUID providerId,
        String providerName,
        String comment
) {
    public static EstimationRs from(EstimationEntity entity) {
        return new EstimationRs(
                entity.getId(),
                entity.getValue(),
                entity.getProvider().getId(),
                entity.getProvider().getProviderName(),
                entity.getComment()
        );
    }
}
