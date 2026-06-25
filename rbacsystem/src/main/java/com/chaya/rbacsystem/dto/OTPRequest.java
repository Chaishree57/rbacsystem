package com.chaya.rbacsystem.dto;

import lombok.Data;

@Data
public class OTPRequest {
    private String email;
    private String otp;
}