package com.example.CodePulse.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "coding_challenge")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CodingChallenge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column (unique = true)
    private Long challengeId;

    private String titre;

    @Column(length = 1000)
    private String description;

    private String tag;

    private Integer duree;
    private String codeUrl;
    private Boolean parameter;
    private Double score;
    private LocalDateTime dateCompletion;
    @Column(name="reminder_sent")
    private Boolean reminderSent = false;
    @Column(name = "reminder_sent_at")
    private LocalDateTime reminderSentAt;



    @OneToMany(mappedBy = "challenge", cascade = CascadeType.ALL)
    private List<Feedback> feedbacks = new ArrayList<>();

    @OneToMany(mappedBy = "challenge", cascade = CascadeType.ALL)
    private List<Notification> notifications = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "utilisateur_id")
    private Utilisateur utilisateur;

}
