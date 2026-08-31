package com.example.CodePulse.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponsableDashboardDto {

    private long totalUtilisateurs;

    private long totalCandidats;

    private long totalManagers;

    private long totalAdminFeedback;

    private long totalAdminChallenge;

    private long totalFeedbacks;

    private long totalChallenges;

    private long totalQuestions;

    private long totalQuestionsArchivees;

    private long totalHistoriqueQuestions;
}