package com.example.CodePulse.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeedbackAnswerDto {

    private Long questionId;

    private String question;

    private String type;

    private String reponseTexte;

    private Integer note;

    private String valeur;

}