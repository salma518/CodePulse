package com.example.CodePulse.auth;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
