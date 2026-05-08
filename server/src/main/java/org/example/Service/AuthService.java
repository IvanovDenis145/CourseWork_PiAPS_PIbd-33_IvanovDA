package org.example.Service;

import org.example.Entities.UserEntity;
import org.example.Entities.Types.*;
import org.example.Error.AlreadyExistsException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserService userService;

    public AuthService(AuthenticationManager authenticationManager,
                       JwtService jwtService,
                       UserService userService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userService = userService;
    }

    @Transactional
    public AuthRs register(RegisterRq request) {

        UserEntity user = userService.create(
                request.username(),
                request.email(),
                request.password(),
                Role.MANAGER
        );
        String token = authenticate(request.username(), request.password());
        return new AuthRs(token, user.getUsername(), user.getRole().name());
    }

    public String authenticate(String username, String password) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserEntity user = (UserEntity) authentication.getPrincipal();
        return jwtService.generateToken(user);
    }

    public UserEntity getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() ||
                "anonymousUser".equals(authentication.getPrincipal())) {
            return null;
        }
        Object principal = authentication.getPrincipal();
        if (principal instanceof UserEntity) {
            return (UserEntity) principal;
        }
        return null;
    }

    public boolean isAdmin() {
        UserEntity user = getCurrentUser();
        return user != null && user.getRole() == Role.ADMIN;
    }

    public boolean hasRole(Role role) {
        UserEntity user = getCurrentUser();
        return user != null && user.getRole() == role;
    }
}