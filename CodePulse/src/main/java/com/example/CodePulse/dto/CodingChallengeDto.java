package com.example.CodePulse.dto;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class CodingChallengeDto {
    private Long id;
    private String titre;
    private String description;
    private String niveau;
    private Integer duree;
    private Double score;
    private LocalDateTime dateCompletion;

}
