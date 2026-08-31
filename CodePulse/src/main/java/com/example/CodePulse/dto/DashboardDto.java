package com.example.CodePulse.dto;

import lombok.Data;

import java.util.List;

@Data
public class DashboardDto {
    private Long totalCandidats;
    private Long totalChallenges;
    private Long totalFeedbacks;
    private Double moyenneFeedback;
    private Double moyenneScore;
    private Long challengesTermines;
    private Long challengesEnCours;
    private Long challengesNonSoumis;
    private List<FeedbackDto> latestFeedbacks;
    private List<String> feedbackLabels;
    private List<Long> feedbackValues;

}
