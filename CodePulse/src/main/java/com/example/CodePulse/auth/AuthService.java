package com.example.CodePulse.auth;
import com.example.CodePulse.entity.AccountActivationToken;
import com.example.CodePulse.entity.Utilisateur;
import com.example.CodePulse.enums.Role;
import com.example.CodePulse.exception.InvalidCredentialsException;
import com.example.CodePulse.repository.UtilisateurRepository;
import com.example.CodePulse.security.JwtService;
import com.example.CodePulse.service.AccountActivationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.CodePulse.exception.AccountDisabledException;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AccountActivationService accountActivationService;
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
                .role(Role.RESPONSABLE) // rôle par défaut
                .build();

        utilisateurRepository.save(utilisateur);

        return new AuthResponse(
                null,
                "Utilisateur enregistré avec succès",
                utilisateur.getNom(),
                utilisateur.getPrenom(),

                utilisateur.getEmail(),

                utilisateur.getRole().name()

        );
    }


    public AuthResponse login(LoginRequest request) {

        Utilisateur utilisateur =
                utilisateurRepository
                        .findByEmail(request.getEmail())
                        .orElseThrow(() ->
                                new InvalidCredentialsException(
                                        "Email ou mot de passe incorrect"
                                )
                        );

        if (!Boolean.TRUE.equals(utilisateur.getActif())) {

            throw new AccountDisabledException(
                    "Votre compte est désactivé."
            );
        }

        boolean passwordCorrect =
                passwordEncoder.matches(
                        request.getPassword(),
                        utilisateur.getPassword()
                );

        if (!passwordCorrect) {

            throw new InvalidCredentialsException(
                    "Email ou mot de passe incorrect"
            );
        }

        if (Boolean.TRUE.equals(
                utilisateur.getFirstLogin()
        )) {

            throw new RuntimeException(
                    "Veuillez créer votre mot de passe."
            );
        }


        String token =
                jwtService.generateToken(
                        utilisateur.getEmail()
                );

        return new AuthResponse(
                token,
                "Connexion réussie",
                utilisateur.getNom(),
                utilisateur.getPrenom(),
                utilisateur.getEmail(),
                utilisateur.getRole().name()
        );
    }

//    public AuthResponse login(LoginRequest request){
//
//        Utilisateur utilisateur = utilisateurRepository.findByEmail(request.getEmail())
//                .orElseThrow(() -> new RuntimeException("Email ou mot de passe incorrect"));
//        if(Boolean.TRUE.equals(utilisateur.getFirstLogin())){
//
//            throw new RuntimeException(
//                    "Veuillez créer votre mot de passe."
//            );
//
//        }
//
//        if(!passwordEncoder.matches(request.getPassword(), utilisateur.getPassword())){
//            throw new RuntimeException("Email ou mot de passe incorrect");
//        }
//
//        String token = jwtService.generateToken(utilisateur.getEmail());
//
//        return new AuthResponse(
//
//                token,
//
//                "Connexion réussie",
//
//                utilisateur.getNom(),
//
//                utilisateur.getPrenom(),
//                utilisateur.getEmail(),
//
//                utilisateur.getRole().name()
//
//        );
//
//    }

    public AuthResponse createPassword(

            CreatePasswordRequest request

    ) {

        AccountActivationToken activationToken =

                accountActivationService

                        .findValidToken(

                                request.getToken()

                        );

        Utilisateur utilisateur =

                activationToken.getUtilisateur();

        if (!Boolean.TRUE.equals(

                utilisateur.getFirstLogin()

        )) {

            throw new RuntimeException(

                    "Mot de passe déjà créé."

            );

        }

        utilisateur.setPassword(

                passwordEncoder.encode(

                        request.getPassword()

                )

        );

        utilisateur.setActif(true);

        utilisateur.setFirstLogin(false);

        utilisateurRepository.save(

                utilisateur

        );

        accountActivationService.markUsed(

                activationToken

        );

        String jwt =

                jwtService.generateToken(

                        utilisateur.getEmail()

                );

        return new AuthResponse(

                jwt,

                "Compte créé avec succès",

                utilisateur.getNom(),

                utilisateur.getPrenom(),

                utilisateur.getEmail(),

                utilisateur.getRole().name()

        );

    }


    public boolean checkFirstLogin(

            String email

    ) {

        Utilisateur utilisateur =

                utilisateurRepository

                        .findByEmail(email)

                        .orElseThrow(() ->

                                new RuntimeException(

                                        "Utilisateur introuvable"

                                )

                        );

        return Boolean.TRUE.equals(

                utilisateur.getFirstLogin()

        );

    }

}


