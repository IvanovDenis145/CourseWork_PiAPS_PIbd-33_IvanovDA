package org.example.Service;

import org.example.Entities.TenderEntity;
import java.util.UUID;

public record TenderRs(
        UUID id,
        String tenderName,
        Double finalEstimation
) {
    public static TenderRs from(TenderEntity entity) {
        return new TenderRs(entity.getId(), entity.getTenderName(), entity.getFinalEstimation());
    }
}
