package com.example.bai1.service;

import com.example.bai1.dto.request.RegisterRequest;
import com.example.bai1.entity.User;

public interface UserService {
    User register(RegisterRequest request);
}
