package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.LoginRequest;
import com.example.studentmanagement.dto.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);
}