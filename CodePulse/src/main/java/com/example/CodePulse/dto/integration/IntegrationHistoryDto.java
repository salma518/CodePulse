package com.example.CodePulse.dto.integration;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IntegrationHistoryDto {

    private LocalDateTime date;

    private String candidat;

    private String challenge;

    private String statut;

}