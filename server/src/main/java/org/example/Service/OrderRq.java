package org.example.Service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record OrderRq(
        @NotBlank String orderName,
        @NotNull int productsQuantity,
        @NotNull Float allPrice,
        @NotNull LocalDate date,
        @NotNull UUID purchasePlanId
) {}