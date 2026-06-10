package org.example.Service;

import jakarta.validation.constraints.NotNull;

public record ChangeStatusRq(
        @NotNull String status,
        String comment
) {}