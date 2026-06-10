package org.example.Service;

import org.example.Entities.TenderEntity;
import org.example.Entities.Types.ProductType;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record TenderRs(
        UUID id,
        String tenderName,
        Double finalEstimation,          // средняя оценка по поставщикам
        List<ProviderInTender> providers
) {
    public static TenderRs from(TenderEntity entity, List<ProviderInTender> providers) {
        return new TenderRs(entity.getId(), entity.getTenderName(),
                entity.getFinalEstimation(), providers);
    }

    public record ProviderInTender(
            UUID id,
            String providerName,
            ProductType productType,
            Double averageEstimation,
            LocalDate participationDate
    ) {}
}