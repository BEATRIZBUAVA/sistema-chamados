package com.chamados.infrastructure.web.controller;

import com.chamados.application.user.AuthResult;
import com.chamados.application.user.AuthService;
import com.chamados.infrastructure.web.dto.request.LoginRequest;
import com.chamados.infrastructure.web.dto.request.RegisterRequest;
import com.chamados.infrastructure.web.dto.response.AuthResponse;
import com.chamados.infrastructure.web.mapper.UserWebMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        AuthResult result = authService.register(request.name(), request.email(), request.password(), request.role());
        return ResponseEntity.ok(new AuthResponse(result.token(), UserWebMapper.toResponse(result.user())));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResult result = authService.login(request.email(), request.password());
        return ResponseEntity.ok(new AuthResponse(result.token(), UserWebMapper.toResponse(result.user())));
    }
}
