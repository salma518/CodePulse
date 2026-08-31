package com.example.CodePulse.dto;

import lombok.Data;

@Data
public class ReponseFeedbackDto {
    private Long questionId;
    private String question;
    private String valeur;
    private String type;

}
