package com.example.CodePulse.repository;

import com.example.CodePulse.entity.Notification;
import com.example.CodePulse.enums.StatutNotification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    Page<Notification> findByUtilisateurIdOrderByDateEnvoiDesc(Long utilisateurId, Pageable pageable);
    List<Notification> findByUtilisateurIdOrderByDateEnvoiDesc(Long utilisateurId);
    List<Notification> findTop5ByUtilisateurIdOrderByDateEnvoiDesc(Long utilisateurId);


    long countByUtilisateurIdAndStatut(Long utilisateurId, StatutNotification statut);


}
