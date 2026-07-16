package com.example.CodePulse.service;

import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.entity.Utilisateur;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    public void sendFeedbackEmail(Utilisateur utilisateur,
                                  CodingChallenge challenge) {

        try {

            Context context = new Context();

            context.setVariable("title", "Challenge terminé");

            context.setVariable("prenom", utilisateur.getPrenom());

            context.setVariable(
                    "message",
                    "Vous avez terminé votre challenge. Merci de compléter votre questionnaire de satisfaction."
            );

            context.setVariable("challenge", challenge.getTitre());

            context.setVariable(
                    "url",
                    "http://localhost:4200/login?challengeId="
                            + challenge.getChallengeId()
            );

            String html =
                    templateEngine.process("mail-template", context);

            MimeMessage mimeMessage =
                    mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setTo(utilisateur.getEmail());

            helper.setSubject("Feedback - Challenge terminé");

            helper.setText(html, true);

            mailSender.send(mimeMessage);

        } catch (Exception e) {

            throw new RuntimeException(e);

        }

    }

    public void sendReminderEmail(Utilisateur utilisateur,
                                  CodingChallenge challenge) {

        try {

            Context context = new Context();

            context.setVariable("title", "Rappel Feedback");

            context.setVariable("prenom", utilisateur.getPrenom());

            context.setVariable(
                    "message",
                    "Nous n'avons pas encore reçu votre questionnaire de satisfaction. Merci de prendre quelques minutes pour le compléter."
            );

            context.setVariable("challenge", challenge.getTitre());

            context.setVariable(
                    "url",
                    "http://localhost:4200/login?challengeId="
                            + challenge.getChallengeId()
            );

            String html =
                    templateEngine.process("mail-template", context);

            MimeMessage mimeMessage =
                    mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setTo(utilisateur.getEmail());

            helper.setSubject("Rappel - Feedback CodePulse");

            helper.setText(html, true);

            mailSender.send(mimeMessage);

        } catch (Exception e) {

            throw new RuntimeException(e);

        }

    }
}