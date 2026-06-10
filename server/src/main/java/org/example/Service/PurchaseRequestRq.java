package org.example.Service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.Entities.Types.ProductType;
import org.example.Entities.Types.Status;
import java.util.UUID;

public record PurchaseRequestRq(
        @NotBlank String productName,
        @NotNull ProductType productType,
        @NotNull Float price,
        @NotNull Status status,
        String image,
        String comments,
        @NotNull UUID divisionId
) {}
