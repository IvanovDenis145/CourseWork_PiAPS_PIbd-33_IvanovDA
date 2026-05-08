package org.example.Service;

import org.example.Entities.UserEntity;
import java.util.UUID;

public record UserRs(
        UUID id,
        String username,
        String email,
        String role,
        boolean enabled
) {
    public static UserRs from(UserEntity entity) {
        return new UserRs(entity.getId(), entity.getUsername(), entity.getEmail(), entity.getRole().name(), entity.isEnabled());
    }
}