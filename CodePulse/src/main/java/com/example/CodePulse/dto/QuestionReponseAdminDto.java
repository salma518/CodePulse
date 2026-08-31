package com.example.CodePulse.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QuestionReponseAdminDto {

    private Long reponseId;

    private Long questionId;

    // Question au moment où le candidat a répondu
    private String questionAvant;

    // Question actuellement enregistrée
    private String questionActuelle;

    private String valeur;

    private String type;

    // Feedback
    private Long feedbackId;
    private String feedback;

    // Candidat
    private Long candidatId;
    private String candidat;
    private String email;

}