package com.chaya.rbacsystem.controller;

import com.chaya.rbacsystem.dto.AuthRequest;
import com.chaya.rbacsystem.dto.AuthResponse;
import com.chaya.rbacsystem.dto.OTPRequest;
import com.chaya.rbacsystem.dto.RegisterRequest;
import com.chaya.rbacsystem.service.impl.AuthServiceImpl;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthServiceImpl authService;

    // REGISTER
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    // LOGIN - generates OTP
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        AuthResponse response = authService.login(request);
        // Response contains: id, email, null role, null token, message = "OTP sent to email"
        return ResponseEntity.ok(response);
    }

    // VERIFY OTP - returns JWT and role
    @PostMapping("/verify-otp")
    public ResponseEntity<AuthResponse> verifyOTP(@RequestBody OTPRequest otpRequest) {
        AuthResponse response = authService.verifyOTP(otpRequest.getEmail(), otpRequest.getOtp());
        return ResponseEntity.ok(response);
    }
}