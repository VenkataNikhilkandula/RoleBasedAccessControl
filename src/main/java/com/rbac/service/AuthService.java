package com.rbac.service;

import com.rbac.dto.AuthResponse;
import com.rbac.dto.LoginRequest;
import com.rbac.dto.RegisterRequest;

public interface AuthService {

    AuthResponse login(LoginRequest request);

    void register(RegisterRequest request);
}