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
    private String email;
    private String role;

    public AuthResponse(String message)
    {
        this.message = message;
    }

//    public AuthResponse login(LoginRequest request) {
//
//        Utilisateur utilisateur = utilisateurRepository.findByEmail(request.getEmail())
//                .orElseThrow(() -> new RuntimeException("Email ou mot de passe incorrect"));
//
//        if (!passwordEncoder.matches(request.getPassword(), utilisateur.getPassword())) {
//            throw new RuntimeException("Email ou mot de passe incorrect");
//        }
//
//        String message = switch (utilisateur.getRole()) {
//            case CANDIDAT -> "Bienvenue Candidat";
//            case COLLABORATEUR -> "Bienvenue Collaborateur";
//            case MANAGER_RH -> "Bienvenue Manager RH";
//            case ADMIN_FEEDBACK -> "Bienvenue Administrateur Feedback";
//            case ADMIN_CHALLENGE -> "Bienvenue Administrateur Challenge";
//        };
//
//        return new AuthResponse(
//                message,
//                utilisateur.getNom(),
//                utilisateur.getEmail(),
//                utilisateur.getRole().name()
//        );
//    }
}
