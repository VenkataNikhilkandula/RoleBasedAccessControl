package com.rbac.dto;

public interface AuthService {
    AuthResponse login(LoginRequest request);
    void register(RegisterRequest request);
}