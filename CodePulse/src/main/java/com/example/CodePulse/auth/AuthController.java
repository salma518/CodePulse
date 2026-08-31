package com.example.CodePulse.auth;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(
            @RequestBody RegisterRequest request){

        return authService.register(request);

    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request){

        return authService.login(request);

    }

    @PostMapping("/create-password")
    public AuthResponse createPassword(
            @RequestBody CreatePasswordRequest request){

        return authService.createPassword(request);

    }
//
//    @GetMapping("/check-first-login")
//    public boolean checkFirstLogin(@RequestParam String email){
//
//        return authService.checkFirstLogin(email);
//
//    }

}