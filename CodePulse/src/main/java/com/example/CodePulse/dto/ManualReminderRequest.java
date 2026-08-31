package com.example.CodePulse.dto;

import lombok.Data;

@Data
public class ManualReminderRequest {

    private Long challengeId;
    private String challengeTitre;
    private String description;
    private String statut;
}