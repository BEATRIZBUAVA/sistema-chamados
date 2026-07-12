package com.chamados.infrastructure.web.controller;

import com.chamados.application.user.UserService;
import com.chamados.infrastructure.web.dto.response.UserResponse;
import com.chamados.infrastructure.web.mapper.UserWebMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> me(Authentication authentication) {
        var user = userService.getById(authentication.getName());
        return ResponseEntity.ok(UserWebMapper.toResponse(user));
    }
}
