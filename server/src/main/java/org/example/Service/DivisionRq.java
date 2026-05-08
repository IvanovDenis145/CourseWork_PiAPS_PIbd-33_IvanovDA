package org.example.Service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.Entities.Types.Division_Type;

public record DivisionRq(
        @NotBlank String name,
        @NotNull Division_Type divisionType
) {}
