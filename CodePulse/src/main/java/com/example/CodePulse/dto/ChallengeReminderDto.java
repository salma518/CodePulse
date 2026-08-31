package com.example.CodePulse.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChallengeReminderDto {

    private Long challengeId;

    private String challengeTitre;

    private String statut;

    private Long utilisateurId;

    private String prenom;

    private String nom;

    private String email;

    private LocalDateTime dateCompletion;
}

