package com.example.CodePulse.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "reponse_feedback")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReponseFeedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String valeur;

    @Column(name = "question_texte", columnDefinition = "TEXT")
    private String questionTexte;

    @ManyToOne
    @JoinColumn(name = "feedback_id")
    @JsonBackReference(value = "feedback-reponses")
    private Feedback feedback;

    @ManyToOne
    @JoinColumn(name = "question_id")
    @JsonBackReference
    private QuestionFeedback question;

}
