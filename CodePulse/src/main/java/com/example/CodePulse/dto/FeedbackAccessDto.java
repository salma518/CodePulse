package com.example.CodePulse.dto;

import lombok.Data;

@Data
public class FeedbackAccessDto {
    private boolean authorized;
    private boolean alreadySubmitted;
}
