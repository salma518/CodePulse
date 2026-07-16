package com.example.CodePulse.dto;

import com.example.CodePulse.enums.StatutFeedback;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FeedbackDto {
    private Long id;
    private Integer noteGlobale;
    private String commentaire;
    private LocalDateTime createdAt;
    private StatutFeedback statut;
    private Long challengeId;

}
