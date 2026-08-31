package com.example.CodePulse.service;

import com.example.CodePulse.entity.AccountActivationToken;
import com.example.CodePulse.entity.Utilisateur;
import com.example.CodePulse.repository.AccountActivationTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountActivationService {

    private final AccountActivationTokenRepository tokenRepository;

    public String createToken(Utilisateur utilisateur) {

        String token = UUID.randomUUID().toString();

        AccountActivationToken activationToken =
                AccountActivationToken.builder()
                        .token(token)
                        .utilisateur(utilisateur)
                        .expiration(LocalDateTime.now().plusHours(24))
                        .used(false)
                        .build();

        tokenRepository.save(activationToken);

        return token;
    }

    public AccountActivationToken findValidToken(String token) {

        AccountActivationToken activationToken =
                tokenRepository.findByToken(token)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Token d'activation invalide"
                                )
                        );

        if (Boolean.TRUE.equals(activationToken.getUsed())) {
            throw new RuntimeException(
                    "Ce lien a déjà été utilisé"
            );
        }

        if (activationToken.getExpiration()
                .isBefore(LocalDateTime.now())) {

            throw new RuntimeException(
                    "Le lien d'activation a expiré"
            );
        }

        return activationToken;
    }

    public void markUsed(AccountActivationToken token) {

        token.setUsed(true);

        tokenRepository.save(token);
    }
}