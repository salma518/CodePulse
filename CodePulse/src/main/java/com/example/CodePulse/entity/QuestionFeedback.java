package com.example.CodePulse.entity;


import com.example.CodePulse.enums.TypeQuestion;
import com.fasterxml.jackson.annotation.JsonManagedReference;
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

    @Column(nullable = false)
    private Boolean archived = false;
    @Transient
    private Boolean deletable;

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<ReponseFeedback> reponses = new ArrayList<>();

}