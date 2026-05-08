package org.example.Service;

public record AuthRs(
        String token,
        String username,
        String role,
        String message
) {
    public AuthRs(String token, String username, String role) {
        this(token, username, role, "Успешная аутентификация");
    }
}