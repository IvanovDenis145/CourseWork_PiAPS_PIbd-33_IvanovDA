package org.example.API;

import org.example.Config.Constants;
import org.example.Service.AuthRq;
import org.example.Service.AuthRs;
import org.example.Service.AuthService;
import org.example.Service.RegisterRq;
import org.example.Service.UserRs;
import org.example.Entities.UserEntity;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(Constants.API_URL + "/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthRs> register(@Valid @RequestBody RegisterRq register) {
        AuthRs response = authService.register(register);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthRs> login(@Valid @RequestBody AuthRq request) {
        String token = authService.authenticate(request.username(), request.password());
        UserEntity user = authService.getCurrentUser();
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        AuthRs response = new AuthRs(token, user.getUsername(), user.getRole().name(), "Вход выполнен успешно");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<UserRs> getCurrentUser() {
        UserEntity user = authService.getCurrentUser();
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(UserRs.from(user));
    }
}