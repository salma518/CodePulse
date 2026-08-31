package com.example.CodePulse.dto;

import com.example.CodePulse.enums.StatutFeedback;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class FeedbackDto {
    private Long id;
    private Integer noteGlobale;
    private String commentaire;
    private LocalDateTime createdAt;
    private String candidat;
    private String email;
    private StatutFeedback statut;
    private Long challengeId;
    private String challenge;
    private List<ReponseFeedbackDto> reponses;

}
