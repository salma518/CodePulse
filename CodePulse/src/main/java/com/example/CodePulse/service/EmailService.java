package com.example.CodePulse.service;

import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.entity.Utilisateur;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendFeedbackEmail(Utilisateur utilisateur,
                                  CodingChallenge challenge) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(utilisateur.getEmail());

        message.setSubject("Feedback - Challenge terminé");

        message.setText(
                "Bonjour " + utilisateur.getNom() + ",\n\n"
                        + "Vous avez terminé le challenge : "
                        + challenge.getTitre() + ".\n\n"
                        + "Merci de compléter votre feedback en cliquant sur le lien suivant :\n\n"
                        + "http://localhost:4200/login?challengeId=" + challenge.getId()
        );

        mailSender.send(message);
    }
}