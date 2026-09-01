package com.example.CodePulse.auth;

import com.example.CodePulse.entity.Utilisateur;
import com.example.CodePulse.service.AccountActivationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final AccountActivationService accountActivationService;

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

    @GetMapping("/activation-info")
    public Map<String, String> activationInfo(
            @RequestParam String token) {

        Utilisateur utilisateur =
                accountActivationService
                        .getUtilisateurFromToken(token);

        return Map.of(
                "email", utilisateur.getEmail()
        );
    }

    @GetMapping("/check-first-login")
    public boolean checkFirstLogin(@RequestParam String email){

        return authService.checkFirstLogin(email);

    }

}