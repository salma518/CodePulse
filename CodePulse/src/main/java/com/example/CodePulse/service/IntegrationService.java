package com.example.CodePulse.service;

import com.example.CodePulse.dto.ChallengeCompletedRequest;
import com.example.CodePulse.dto.CodingChallengeDto;
import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.entity.Utilisateur;
import com.example.CodePulse.repository.CodingChallengeRepository;
import com.example.CodePulse.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class IntegrationService {

    private final UtilisateurRepository utilisateurRepository;
    private final CodingChallengeRepository codingChallengeRepository;
    private final NotificationService notificationService;
    private final EmailService emailService;

    public void processChallenge(ChallengeCompletedRequest request) {

        log.info("===== Début intégration Coding Challenge =====");

        // 1. Recherche de l'utilisateur
        Utilisateur utilisateur = utilisateurRepository
                .findByEmail(request.getUser().getEmail())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Utilisateur introuvable : "
                                        + request.getUser().getEmail()));

        log.info("Utilisateur trouvé : {}", utilisateur.getEmail());

        // 2. Mapping DTO -> Entity
        CodingChallengeDto dto = request.getChallenge();

        CodingChallenge challenge = CodingChallenge.builder()
                .titre(dto.getTitre())
                .description(dto.getDescription())
                .niveau(dto.getNiveau())
                .duree(dto.getDuree())
                .score(dto.getScore())
                .dateCompletion(dto.getDateCompletion())
                .build();

        // 3. Sauvegarde
        codingChallengeRepository.save(challenge);

        notificationService.createNotification(utilisateur, challenge);
        emailService.sendFeedbackEmail(utilisateur, challenge);

        log.info("Challenge enregistré : {}", challenge.getTitre());



        log.info("===== Fin intégration =====");
    }

}