package org.example.Service;

import org.example.Entities.DeliveryEntity;
import org.example.Entities.Types.DeliveryStatus;
import java.time.LocalDate;
import java.util.UUID;

public record DeliveryRs(
        UUID id,
        String deliveryName,
        int productsQuantity,
        Float allPrice,
        LocalDate date,
        LocalDate deliveryTime,
        DeliveryStatus status,
        UUID orderId,
        String orderName
) {
    public static DeliveryRs from(DeliveryEntity entity) {
        return new DeliveryRs(
                entity.getId(),
                entity.getDeliveryName(),
                entity.getProductsQuantity(),
                entity.getAllPrice(),
                entity.getDate(),
                entity.getDeliveryTime(),
                entity.getStatus(),
                entity.getOrder().getId(),
                entity.getOrder().getOrderName()
        );
    }
}
