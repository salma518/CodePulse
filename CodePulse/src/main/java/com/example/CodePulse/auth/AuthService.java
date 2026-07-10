package com.example.CodePulse.auth;
import com.example.CodePulse.entity.Utilisateur;
import com.example.CodePulse.enums.Role;
import com.example.CodePulse.repository.UtilisateurRepository;
import com.example.CodePulse.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    // Enregistrement
    public AuthResponse register(RegisterRequest request){

        // Vérifier si l'email existe déjà
        if(utilisateurRepository.findByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Email déjà utilisé");
        }

        Utilisateur utilisateur = Utilisateur.builder()
                .nom(request.getNom())
                .prenom(request.getPrenom())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.ADMIN_FEEDBACK) // rôle par défaut
                .build();

        utilisateurRepository.save(utilisateur);

        return new AuthResponse(
                null,
                "Utilisateur enregistré avec succès",
                utilisateur.getNom(),

                utilisateur.getEmail(),

                utilisateur.getRole().name()

        );
    }


    public AuthResponse login(LoginRequest request){

        Utilisateur utilisateur = utilisateurRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Email ou mot de passe incorrect"));

        if(!passwordEncoder.matches(request.getPassword(), utilisateur.getPassword())){
            throw new RuntimeException("Email ou mot de passe incorrect");
        }

        String token = jwtService.generateToken(utilisateur.getEmail());

        return new AuthResponse(

                token,

                "Connexion réussie",

                utilisateur.getNom(),

                utilisateur.getEmail(),

                utilisateur.getRole().name()

        );

    }

}