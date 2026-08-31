package com.example.CodePulse.entity;

import com.example.CodePulse.enums.StatutFeedback;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "feedback",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"utilisateur_id","challenge_id"})
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer noteGlobale;

    @Column(length = 1000)
    private String commentaire;

    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private StatutFeedback statut;

    @ManyToOne
    @JoinColumn(name = "utilisateur_id")
    @JsonBackReference(value = "utilisateur-feedbacks")
    private Utilisateur utilisateur;

    @ManyToOne
    @JoinColumn(name = "challenge_id")
    @JsonBackReference(value = "challenge-feedbacks")
    private CodingChallenge challenge;

    @Builder.Default
    @OneToMany(mappedBy = "feedback", cascade = CascadeType.ALL, orphanRemoval = true) //facilite la supp des re^ponse lorsqu un feedback est supp
    @JsonManagedReference(value = "feedback-reponses")
    private List<ReponseFeedback> reponses = new ArrayList<>();

}
