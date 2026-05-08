package org.example.Service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ChangePasswordRq(
        @NotBlank @Size(min = 6, max = 100) String newPassword
) {}