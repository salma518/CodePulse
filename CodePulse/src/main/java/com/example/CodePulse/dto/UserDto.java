package com.example.CodePulse.dto;

import com.example.CodePulse.enums.Role;
import lombok.Data;

@Data
public class UserDto {

    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private Role role;
    private Boolean enabled;
    private Boolean archived;
    private Boolean firstLogin;
    private Double performance;
    private Long totalChallenges;
    private Long totalFeedbacks;
    private Double moyenneFeedbacks;
    private String dernierChallenge;

}