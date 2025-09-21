package com.example.vendas_api.auth;

import com.example.vendas_api.model.User;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody UserRegisterRequest userRequest) {
        log.info("Registering user: {}", userRequest.email());
        User registeredUser = authService.registerUser(userRequest);
        log.info("User registered successfully: {}", registeredUser.getEmail());
        return ResponseEntity.ok(registeredUser);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(@RequestBody LoginRequest loginRequest) {
        log.info("Login attempt for user: {}", loginRequest.email());
        String token = authService.loginUser(loginRequest.email(), loginRequest.password());
        if (token != null) {
            log.info("Login successful for user: {}", loginRequest.email());
            return ResponseEntity.ok(new LoginResponse(token));
        } else {
            log.warn("Login failed for user: {}", loginRequest.email());
            return ResponseEntity.status(401).build(); // Unauthorized
        }
    }

    private record LoginRequest(String email, String password) {}
    private record LoginResponse(String token) {}
    public record UserRegisterRequest(String email, String password) {} // New record for registration
}