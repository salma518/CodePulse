package com.example.CodePulse.dto;

import com.example.CodePulse.enums.QuestionAction;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionHistoryDto {

    private Long id;

    private Long questionId;

    private String questionTextAvant;

    private String questionTextApres;

    private QuestionAction action;

    private Long utilisateurId;

    private String utilisateurNom;

    private String utilisateurPrenom;

    private String utilisateurEmail;

    private LocalDateTime dateAction;
}