package org.example.Service;

import jakarta.validation.constraints.NotBlank;

public record TenderRq(
        @NotBlank String tenderName,
        Double finalEstimation
) {}
