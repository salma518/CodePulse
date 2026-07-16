package com.example.CodePulse.entity;


import com.example.CodePulse.enums.TypeQuestion;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "question_feedback")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionFeedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String libelle;

    @Enumerated(EnumType.STRING)
    private TypeQuestion type;

    private Boolean obligatoire;

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL)
    private List<ReponseFeedback> reponses = new ArrayList<>();

}