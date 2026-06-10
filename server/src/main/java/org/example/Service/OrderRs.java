package org.example.Service;

import org.example.Entities.OrderEntity;
import java.time.LocalDate;
import java.util.UUID;

public record OrderRs(
        UUID id,
        String orderName,
        int productsQuantity,
        Float allPrice,
        LocalDate date,
        UUID purchasePlanId,
        String purchasePlanName
) {
    public static OrderRs from(OrderEntity entity) {
        return new OrderRs(
                entity.getId(),
                entity.getOrderName(),
                entity.getProductsQuantity(),
                entity.getAllPrice(),
                entity.getDate(),
                entity.getPurchasePlan().getId(),
                entity.getPurchasePlan().getPlanName()
        );
    }
}