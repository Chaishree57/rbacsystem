package com.chaya.rbacsystem.service.impl;

import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.chaya.rbacsystem.dto.AuthRequest;
import com.chaya.rbacsystem.dto.AuthResponse;
import com.chaya.rbacsystem.dto.RegisterRequest;
import com.chaya.rbacsystem.entity.Role;
import com.chaya.rbacsystem.entity.User;
import com.chaya.rbacsystem.repository.RoleRepository;
import com.chaya.rbacsystem.repository.UserRepository;
import com.chaya.rbacsystem.security.JwtUtil;
import com.chaya.rbacsystem.service.AuthService;
import com.chaya.rbacsystem.service.EmailService;
import com.chaya.rbacsystem.util.OTPUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final EmailService emailService;

    // REGISTER
    @Override
    public String register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Role role = roleRepository.findByName(request.getRole())
                .orElseThrow(() -> new RuntimeException("Role not found"));

        User user = User.builder()

                .name(request.getName())

                .email(request.getEmail())

                .password(
                        passwordEncoder.encode(request.getPassword())
                )

                .roles(Set.of(role))

                .build();

        userRepository.save(user);

        return "User registered successfully";
    }

     @Override
public AuthResponse login(AuthRequest request) {

    User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("User not found"));

    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
        throw new RuntimeException("Invalid password");
    }

    // Generate OTP
    String otp = OTPUtil.generateOTP();
    user.setOtpCode(passwordEncoder.encode(otp));
    user.setOtpExpiry(System.currentTimeMillis() + 5 * 60 * 1000); // 5 min expiry
    user.setOtpAttempts(0);
    userRepository.save(user);

    // Send OTP email
    emailService.sendOTP(user.getEmail(), otp);

    return new AuthResponse(user.getId(), user.getEmail(), null, null, "OTP sent to email");
}

public AuthResponse verifyOTP(String email, String otpInput) {
    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    if (user.getOtpExpiry() < System.currentTimeMillis()) {
        throw new RuntimeException("OTP expired");
    }

    if (!passwordEncoder.matches(otpInput, user.getOtpCode())) {
        user.setOtpAttempts(user.getOtpAttempts() + 1);
        userRepository.save(user);
        throw new RuntimeException("Invalid OTP");
    }

    // OTP correct – reset OTP fields
    user.setOtpCode(null);
    user.setOtpExpiry(null);
    user.setOtpAttempts(0);
    userRepository.save(user);

    String token = jwtUtil.generateToken(user);
    String role = user.getRoles().stream().findFirst().get().getName();

    return new AuthResponse(user.getId(), user.getEmail(), role, token, "OTP verified");
}

}