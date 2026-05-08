package org.example.Service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.Entities.Types.Product_Type;
import org.example.Entities.Types.Status;
import java.util.UUID;

public record PurchaseRequestRq(
        @NotBlank String productName,
        @NotNull Product_Type productType,
        @NotNull Float price,
        @NotNull Status status,
        String image,
        String comments,
        @NotNull UUID divisionId
) {}
