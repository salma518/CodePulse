package com.example.CodePulse.service;

import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.entity.Feedback;
import com.example.CodePulse.repository.CodingChallengeRepository;
import com.example.CodePulse.repository.FeedbackRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReminderService {

    private final CodingChallengeRepository challengeRepository;

    private final FeedbackRepository feedbackRepository;

    private final EmailService emailService;

    @Scheduled(fixedRate = 300000)
    public void envoyerRappels() {

        log.info("Recherche des feedbacks manquants...");

        for (CodingChallenge challenge : challengeRepository.findAll()) {

            if (challenge.getUtilisateur() == null)
                continue;

            Optional<Feedback> feedback =
                    feedbackRepository.findByUtilisateurIdAndChallengeId(
                            challenge.getUtilisateur().getId(),
                            challenge.getId());

            if (feedback.isEmpty()
                    && !challenge.getReminderSent()
                    && challenge.getDateCompletion()
                    .isBefore(LocalDateTime.now().minusMinutes(5))) {

                emailService.sendReminderEmail(
                        challenge.getUtilisateur(),
                        challenge);

                challenge.setReminderSent(true);
                challenge.setReminderSentAt(LocalDateTime.now());

                challengeRepository.save(challenge);
            }

        }

    }

}