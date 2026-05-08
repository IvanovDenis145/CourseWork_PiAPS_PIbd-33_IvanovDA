package org.example.Service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.Entities.Types.DeliveryStatus;
import java.time.LocalDate;
import java.util.UUID;

public record DeliveryRq(
        @NotBlank String deliveryName,
        @NotNull int productsQuantity,
        @NotNull Float allPrice,
        @NotNull LocalDate date,
        @NotNull LocalDate deliveryTime,
        @NotNull DeliveryStatus status,
        @NotNull UUID orderId
) {}
