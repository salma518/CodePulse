package com.example.CodePulse.dto;

import lombok.Data;

@Data
public class ChallengeCompletedRequest {
    private UserDto user;
    private CodingChallengeDto challenge;
}
