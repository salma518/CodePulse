package com.example.CodePulse.service;

import com.example.CodePulse.dto.ChallengeCompletedRequest;
import com.example.CodePulse.dto.CodingChallengeDto;
import com.example.CodePulse.dto.integration.IntegrationHistoryDto;
import com.example.CodePulse.dto.integration.IntegrationStatusDto;
import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.entity.Feedback;
import com.example.CodePulse.entity.Utilisateur;
import com.example.CodePulse.enums.StatutFeedback;
import com.example.CodePulse.repository.CodingChallengeRepository;
import com.example.CodePulse.repository.FeedbackRepository;
import com.example.CodePulse.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class IntegrationService {

    private final UtilisateurRepository utilisateurRepository;
    private final CodingChallengeRepository codingChallengeRepository;
    private final NotificationService notificationService;
    private final EmailService emailService;
    private final FeedbackRepository feedbackRepository;

    public void processChallenge(ChallengeCompletedRequest request) {

        log.info("========== Début Intégration ==========");

        // Recherche de l'utilisateur
        Utilisateur utilisateur =
                utilisateurRepository
                        .findByEmail(request.getUser().getEmail())
                        .orElse(null);

        log.info("Utilisateur trouvé : {}", utilisateur);

        boolean nouvelUtilisateur = false;

        if(utilisateur == null){
            log.info(">>>Creation d'un nouveau candidat");

            utilisateur = Utilisateur.builder()

                    .nom(request.getUser().getNom())

                    .prenom(request.getUser().getPrenom())

                    .email(request.getUser().getEmail())

                    .password(null)

                    .actif(false)

                    .firstLogin(true)

                    .role(com.example.CodePulse.enums.Role.CANDIDAT)

                    .build();

            utilisateur =
                    utilisateurRepository.save(utilisateur);

            nouvelUtilisateur = true;

            log.info("Nouveau candidat créé : {}",
                    utilisateur.getEmail());

        }else{

            log.info("Utilisateur existant : {}",
                    utilisateur.getEmail());

        }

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
        challenge.setScore(dto.getScore());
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
//        if (nouveauChallenge) {
//
//            Feedback feedback = new Feedback();
//            feedback.setUtilisateur(utilisateur);
//            feedback.setChallenge(challenge);
//            feedback.setCreatedAt(LocalDateTime.now());
//            feedback.setStatut(StatutFeedback.NON_SOUMIS);
//
//            feedbackRepository.save(feedback);
//
//            notificationService.createNotification(utilisateur, challenge);
//
//            try {
//                if(nouvelUtilisateur){
//
//                    emailService.sendCreatePasswordEmail(
//                            utilisateur,
//                            challenge
//                    );
//
//                }else{
//
//                    emailService.sendFeedbackEmail(
//                            utilisateur,
//                            challenge
//                    );
//
//                }
//
//            } catch (Exception e) {
//
//                log.error("Erreur lors de l'envoi de l'email : {}", e.getMessage());
//
//            }
//        } else {
//
//            log.info("Aucun email ni notification (challenge déjà existant)");
//
//        }

        // Création du feedback uniquement s'il n'existe pas déjà
        Feedback feedback =
                feedbackRepository
                        .findByUtilisateurAndChallenge(utilisateur, challenge)
                        .orElse(null);

        if (feedback == null) {

            feedback = new Feedback();

            feedback.setUtilisateur(utilisateur);

            feedback.setChallenge(challenge);

            feedback.setCreatedAt(LocalDateTime.now());

            feedback.setStatut(StatutFeedback.NON_SOUMIS);

            feedbackRepository.save(feedback);

            notificationService.createNotification(utilisateur, challenge);

            log.info("Feedback créé");

        } else {

            log.info("Feedback déjà existant");

        }

// Envoi de l'email
        try {

            if (Boolean.TRUE.equals(utilisateur.getFirstLogin())) {

                log.info("Envoi mail création compte");

                emailService.sendCreatePasswordEmail(
                        utilisateur,
                        challenge
                );

            } else {

                log.info("Envoi mail feedback");

                emailService.sendFeedbackEmail(
                        utilisateur,
                        challenge
                );

            }

        } catch (Exception e) {

            log.error("Erreur email", e);

        }
        log.info("========== Fin Intégration ==========");

    }

    public IntegrationStatusDto getStatus() {

        CodingChallenge lastChallenge =
                codingChallengeRepository.findTopByOrderByDateCompletionDesc();

        return IntegrationStatusDto.builder()
                .service("UP")
                .totalChallenges(codingChallengeRepository.count())
                .totalCandidates(
                        utilisateurRepository.countByRole(
                                com.example.CodePulse.enums.Role.CANDIDAT
                        )
                )
                .totalFeedbacks(feedbackRepository.count())
                .lastIntegration(
                        lastChallenge != null
                                ? lastChallenge.getDateCompletion()
                                : null
                )
                .build();
    }

    public Page<IntegrationHistoryDto> getHistory(
            int page,
            int size,
            String search
    ) {

        Page<Feedback> feedbacks =
                feedbackRepository
                        .findByUtilisateurNomContainingIgnoreCaseOrUtilisateurPrenomContainingIgnoreCaseOrChallengeTitreContainingIgnoreCase(

                                search,
                                search,
                                search,

                                PageRequest.of(page, size)

                        );

        List<IntegrationHistoryDto> dto =
                feedbacks.getContent()

                        .stream()

                        .map(f ->

                                IntegrationHistoryDto.builder()

                                        .date(f.getCreatedAt())

                                        .candidat(

                                                f.getUtilisateur().getPrenom()

                                                        + " "

                                                        + f.getUtilisateur().getNom()

                                        )

                                        .challenge(

                                                f.getChallenge().getTitre()

                                        )

                                        .statut(

                                                f.getStatut().name()

                                        )

                                        .build()

                        )

                        .toList();

        return new PageImpl<>(

                dto,

                feedbacks.getPageable(),

                feedbacks.getTotalElements()

        );

    }

}