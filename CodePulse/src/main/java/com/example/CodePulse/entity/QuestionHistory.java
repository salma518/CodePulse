package com.example.CodePulse.entity;

import com.example.CodePulse.enums.QuestionAction;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "question_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long questionId;
    @Column(columnDefinition = "TEXT")
    private String questionTextAvant;

    @Column(columnDefinition = "TEXT")
    private String questionTextApres;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuestionAction action;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private Utilisateur utilisateur;

    @Column(nullable = false)
    private LocalDateTime dateAction;
}