package com.example.CodePulse.dto;

import com.example.CodePulse.enums.StatutFeedback;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeedbackDetailDto {

    private Long id;

    private String candidat;

    private String email;

    private LocalDateTime createdAt;

    private Integer noteGlobale;

    private StatutFeedback statut;

    private Double score;

    private List<FeedbackAnswerDto> reponses;

    private String challenge;

}