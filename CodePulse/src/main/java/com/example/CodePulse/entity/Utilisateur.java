package com.example.CodePulse.entity;

import com.example.CodePulse.enums.Role;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "utilisateur")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false, unique = true)
    private String email;

    /**
     * null tant que le candidat n'a pas créé son mot de passe
     */
    @Column
    private String password;

    /**
     * Compte activé ou non
     */
    @Builder.Default
    @Column(nullable = false)
    private Boolean actif = false;

    /**
     * Première connexion
     */
    @Builder.Default
    @Column(nullable = false)
    private Boolean firstLogin = true;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column(nullable = false)
    @Builder.Default
    private  Boolean archived = false;

    @OneToMany(mappedBy = "utilisateur", cascade = CascadeType.ALL)
    @Builder.Default
    private List<Feedback> feedbacks = new ArrayList<>();

    @OneToMany(mappedBy = "utilisateur", cascade = CascadeType.ALL)
    @Builder.Default
    private List<Notification> notifications = new ArrayList<>();

}