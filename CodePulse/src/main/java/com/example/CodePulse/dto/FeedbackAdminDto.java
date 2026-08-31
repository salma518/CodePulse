package com.example.CodePulse.dto;

import com.example.CodePulse.enums.StatutFeedback;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeedbackAdminDto {

    private Long id;
    private Long challengeId;

    private String candidat;

    private String email;

    private LocalDateTime createdAt;

    private StatutFeedback statut;

    private Integer noteGlobale;

    private Integer nombreQuestions;

    private Integer nombreReponses;

    private String challenge;

    private Double score;

}