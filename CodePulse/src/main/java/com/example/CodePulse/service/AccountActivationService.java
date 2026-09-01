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

        /*
         * Un utilisateur ne doit avoir qu'un seul token d'activation.
         * Si un token existe déjà, on le réutilise ou on le régénère
         * s'il est expiré/utilisé.
         */

        AccountActivationToken activationToken =
                tokenRepository.findByUtilisateur(utilisateur)
                        .orElse(null);

        // --------------------------------------------------
        // TOKEN EXISTANT
        // --------------------------------------------------

        if (activationToken != null) {

            // Token encore valide
            if (!Boolean.TRUE.equals(activationToken.getUsed())
                    && activationToken.getExpiration()
                    .isAfter(LocalDateTime.now())) {

                return activationToken.getToken();
            }

            // Token utilisé ou expiré :
            // on génère un nouveau token dans la même ligne
            activationToken.setToken(
                    UUID.randomUUID().toString()
            );

            activationToken.setExpiration(
                    LocalDateTime.now().plusHours(24)
            );

            activationToken.setUsed(false);

            tokenRepository.save(activationToken);

            return activationToken.getToken();
        }

        // --------------------------------------------------
        // PREMIER TOKEN DE L'UTILISATEUR
        // --------------------------------------------------

        String token = UUID.randomUUID().toString();

        activationToken =
                AccountActivationToken.builder()
                        .token(token)
                        .utilisateur(utilisateur)
                        .expiration(
                                LocalDateTime.now().plusHours(24)
                        )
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

    public Utilisateur getUtilisateurFromToken(String token) {

        AccountActivationToken activationToken =
                findValidToken(token);

        return activationToken.getUtilisateur();
    }

    public void markUsed(AccountActivationToken token) {

        token.setUsed(true);

        tokenRepository.save(token);
    }
}
