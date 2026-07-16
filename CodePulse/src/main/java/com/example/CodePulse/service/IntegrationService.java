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

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class IntegrationService {

    private final UtilisateurRepository utilisateurRepository;
    private final CodingChallengeRepository codingChallengeRepository;
    private final NotificationService notificationService;
    private final EmailService emailService;

    public void processChallenge(ChallengeCompletedRequest request) {

        log.info("========== Début Intégration ==========");

        // Recherche de l'utilisateur
        Utilisateur utilisateur = utilisateurRepository
                .findByEmail(request.getUser().getEmail())
                .orElseThrow(() -> new RuntimeException(
                        "Utilisateur introuvable : " + request.getUser().getEmail()));

        log.info("Utilisateur trouvé : {}", utilisateur.getEmail());

        CodingChallengeDto dto = request.getChallenge();

        // Recherche du challenge
        CodingChallenge challenge = codingChallengeRepository
                .findByChallengeId(dto.getId())
                .orElse(null);

        boolean nouveauChallenge = false;

        if (challenge == null) {

            challenge = new CodingChallenge();

            challenge.setChallengeId(dto.getId());

            // Initialisation des rappels
            challenge.setReminderSent(false);
            challenge.setReminderSentAt(null);

            nouveauChallenge = true;

            log.info("Nouveau challenge détecté");

        } else {

            log.info("Challenge déjà existant : mise à jour");

        }

        // Mise à jour des informations
        challenge.setTitre(dto.getTitre());
        challenge.setDescription(dto.getDescription());
        challenge.setTag(dto.getTag());
        challenge.setDuree(dto.getDuree());
        challenge.setCodeUrl(dto.getCodeUrl());
        challenge.setParameter(dto.getParameter());

        challenge.setDateCompletion(
                dto.getDateCompletion() != null
                        ? dto.getDateCompletion()
                        : LocalDateTime.now()
        );

        challenge.setUtilisateur(utilisateur);

        codingChallengeRepository.save(challenge);

        log.info("Challenge enregistré : {}", challenge.getTitre());

        // Notification et email uniquement lors de la première intégration
        if (nouveauChallenge) {

            notificationService.createNotification(utilisateur, challenge);

            log.info("Notification créée");

            try {

                emailService.sendFeedbackEmail(utilisateur, challenge);

                log.info("Email envoyé à {}", utilisateur.getEmail());

            } catch (Exception e) {

                log.error("Erreur lors de l'envoi de l'email : {}", e.getMessage());

            }
        } else {

            log.info("Aucun email ni notification (challenge déjà existant)");

        }

        log.info("========== Fin Intégration ==========");

    }

}