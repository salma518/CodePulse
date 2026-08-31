package com.example.CodePulse.service;

import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.entity.Notification;
import com.example.CodePulse.entity.Utilisateur;
import com.example.CodePulse.enums.StatutNotification;
import com.example.CodePulse.repository.NotificationRepository;
import com.example.CodePulse.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.example.CodePulse.dto.NotificationResponse;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UtilisateurRepository utilisateurRepository;

    public Notification createNotification(Utilisateur utilisateur,
                                           CodingChallenge challenge) {

        Notification notification = Notification.builder()
                .utilisateur(utilisateur)
                .challenge(challenge)
                .dateEnvoi(LocalDateTime.now())
                .message("Votre challenge \"" + challenge.getTitre() + "\" est terminé. Merci de compléter votre feedback.")
                .statut(StatutNotification.EN_ATTENTE)
                .build();

        return notificationRepository.save(notification);
    }

    public Page<NotificationResponse> getMyNotifications(
            int page,
            int size
    ) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Utilisateur utilisateur = utilisateurRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Utilisateur introuvable")
                );

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(
                                Sort.Direction.DESC,
                                "dateEnvoi"
                        )
                );

        return notificationRepository
                .findByUtilisateurIdOrderByDateEnvoiDesc(
                        utilisateur.getId(),
                        pageable
                )
                .map(notification ->
                        NotificationResponse.builder()

                                .id(notification.getId())

                                .message(notification.getMessage())

                                .dateEnvoi(
                                        notification.getDateEnvoi()
                                )

                                .statut(
                                        notification.getStatut().name()
                                )

                                .challengeId(
                                        notification
                                                .getChallenge()
                                                .getChallengeId()
                                )

                                .challengeTitre(
                                        notification
                                                .getChallenge()
                                                .getTitre()
                                )

                                .build()
                );
    }

    public long getUnreadCount() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Utilisateur utilisateur = utilisateurRepository
                .findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        return notificationRepository
                .countByUtilisateurIdAndStatut(
                        utilisateur.getId(),
                        StatutNotification.EN_ATTENTE
                );
    }

    public void markAsRead(Long id) {

        Notification notification =
                notificationRepository.findById(id)
                        .orElseThrow();
        System.out.println("Notification: " + notification.getId());

        notification.setStatut(StatutNotification.ENVOYE);

        notificationRepository.save(notification);

    }

    public void markAllAsRead() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Utilisateur utilisateur = utilisateurRepository
                .findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        List<Notification> notifications =
                notificationRepository.findByUtilisateurIdOrderByDateEnvoiDesc(
                        utilisateur.getId()
                );

        notifications.forEach(notification ->
                notification.setStatut(StatutNotification.ENVOYE));

        notificationRepository.saveAll(notifications);

    }

}