package com.example.CodePulse.dto.integration;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IntegrationStatusDto {

    private String service;

    private Long totalChallenges;

    private Long totalCandidates;

    private Long totalFeedbacks;

    private LocalDateTime lastIntegration;

}