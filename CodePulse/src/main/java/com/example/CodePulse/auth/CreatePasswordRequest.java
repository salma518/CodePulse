package com.example.CodePulse.auth;

import lombok.Data;

@Data
public class CreatePasswordRequest {

    private String token;

    private String password;

}