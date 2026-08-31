package com.example.CodePulse.dto;

import com.example.CodePulse.enums.TypeQuestion;
import lombok.Data;

@Data
public class QuestionFeedbackDto {

    private Long id;

    private String libelle;

    private TypeQuestion type;

    private Boolean obligatoire;

    private Boolean archived;

    private boolean deletable;

}