package com.example.CodePulse.dto;

import lombok.Data;

import java.util.List;

@Data
public class FeedbackDashboardDto {

    private Long totalFeedbacks;

    private Double moyenneNotes;

    private Long feedbacksSemaine;

    private Double tauxReponse;

    private Long nbSoumis;

    private Long nbBrouillons;

    private Long nbNonSoumis;

    private List<String> evolutionLabels;

    private List<Long> evolutionValues;

    private List<FeedbackDto> derniersFeedbacks;

}
