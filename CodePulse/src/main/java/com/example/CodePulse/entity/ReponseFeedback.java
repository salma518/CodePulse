package com.example.CodePulse.entity;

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

    @ManyToOne
    @JoinColumn(name = "feedback_id")
    private Feedback feedback;

    @ManyToOne
    @JoinColumn(name = "question_id")
    private QuestionFeedback question;

}
