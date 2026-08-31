package com.example.CodePulse.repository;

import com.example.CodePulse.entity.AccountActivationToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountActivationTokenRepository
        extends JpaRepository<AccountActivationToken, Long> {

    Optional<AccountActivationToken> findByToken(String token);

    void deleteByUtilisateurId(Long utilisateurId);
}