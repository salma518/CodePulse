package com.example.CodePulse.auth;

import com.example.CodePulse.entity.Utilisateur;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;




import static com.example.CodePulse.enums.Role.CANDIDAT;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {
    private String token;
    private String message;
    private String nom;
    private String prenom;
    private String email;
    private String role;

    public AuthResponse(String message)
    {
        this.message = message;
    }

}
