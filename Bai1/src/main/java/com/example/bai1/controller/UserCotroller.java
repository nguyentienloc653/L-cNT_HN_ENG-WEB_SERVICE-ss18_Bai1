package com.example.bai1.controller;

import com.example.bai1.dto.request.LoginRequest;
import com.example.bai1.dto.request.RegisterRequest;
import com.example.bai1.dto.response.AuthResponse;
import com.example.bai1.entity.User;
import com.example.bai1.service.AuthService;
import com.example.bai1.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserCotroller {
    private final UserService userService;
    private final AuthService authService;

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return new AuthResponse(authService.login(request));
    }
}
