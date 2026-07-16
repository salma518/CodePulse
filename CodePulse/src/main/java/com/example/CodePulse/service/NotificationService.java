package com.example.CodePulse.service;

import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.entity.Notification;
import com.example.CodePulse.entity.Utilisateur;
import com.example.CodePulse.enums.StatutNotification;
import com.example.CodePulse.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public Notification createNotification(Utilisateur utilisateur,
                                           CodingChallenge challenge) {

        Notification notification = Notification.builder()
                .utilisateur(utilisateur)
                .challenge(challenge)
                .dateEnvoi(LocalDateTime.now())
                .statut(StatutNotification.ECHEC)
                .build();

        return notificationRepository.save(notification);
    }

}