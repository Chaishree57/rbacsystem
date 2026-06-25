package com.chaya.rbacsystem.service;

import com.chaya.rbacsystem.dto.AuthRequest;
import com.chaya.rbacsystem.dto.AuthResponse;
import com.chaya.rbacsystem.dto.RegisterRequest;

public interface AuthService {
    String register(RegisterRequest request);
    AuthResponse login(AuthRequest request);
}