package org.example.Service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.Entities.Types.DivisionType;

public record DivisionRq(
        @NotBlank String name,
        @NotNull DivisionType divisionType
) {}
