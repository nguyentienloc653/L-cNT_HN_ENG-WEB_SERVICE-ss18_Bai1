package com.example.bai1.service;

import com.example.bai1.dto.request.LoginRequest;

public interface AuthService {
    String login(LoginRequest request);
}
