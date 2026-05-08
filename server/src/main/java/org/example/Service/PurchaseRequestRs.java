package org.example.Service;

import org.example.Entities.PurchaseRequestEntity;
import org.example.Entities.Types.Product_Type;
import org.example.Entities.Types.Status;
import java.util.UUID;

public record PurchaseRequestRs(
        UUID id,
        String productName,
        Product_Type productType,
        Float price,
        Status status,
        String image,
        String comments,
        UUID divisionId,
        String divisionName
) {
    public static PurchaseRequestRs from(PurchaseRequestEntity entity) {
        return new PurchaseRequestRs(
                entity.getId(),
                entity.getProductName(),
                entity.getProduct_type(),
                entity.getPrice(),
                entity.getStatus(),
                entity.getImage(),
                entity.getComments(),
                entity.getDivision().getId(),
                entity.getDivision().getName()
        );
    }
}
