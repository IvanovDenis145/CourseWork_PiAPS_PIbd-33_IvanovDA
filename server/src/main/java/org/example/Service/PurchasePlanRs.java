package org.example.Service;

import org.example.Entities.PurchasePlanEntity;
import org.example.Entities.Types.Status;
import java.time.LocalDate;
import java.util.UUID;

public record PurchasePlanRs(
        UUID id,
        String planName,
        LocalDate date,
        Float price,
        Status status,
        String comments,
        UUID providerId,
        String providerName
) {
    public static PurchasePlanRs from(PurchasePlanEntity entity) {
        return new PurchasePlanRs(
                entity.getId(),
                entity.getPlanName(),
                entity.getDate(),
                entity.getPrice(),
                entity.getStatus(),
                entity.getComments(),
                entity.getProvider().getId(),
                entity.getProvider().getProviderName()
        );
    }
}