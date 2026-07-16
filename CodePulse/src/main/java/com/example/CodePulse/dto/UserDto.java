package com.example.CodePulse.dto;

import lombok.Data;

@Data
public class UserDto {

    private Long id;
    private String nom;
    private String prenom;
    private String userName;
    private String email;
    private Boolean status;

}