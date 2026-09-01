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

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;
    private final AccountActivationService accountActivationService;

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

            helper.setSubject("Feedback -" + challenge.getTitre());

            helper.setText(html, true);

            mailSender.send(mimeMessage);

        } catch (Exception e) {

            throw new RuntimeException(e);

        }

    }
//
//    public void sendCreatePasswordEmail(Utilisateur utilisateur,
//                                        CodingChallenge challenge) {
//        System.out.println("==========ENVOI EMAIL CREATE PASSWORD ====");
//
//        try {
//
//            Context context = new Context();
//
//            context.setVariable("title", "Bienvenue sur CodePulse");
//
//            context.setVariable("prenom", utilisateur.getPrenom());
//
//            context.setVariable(
//                    "message",
//                    "Votre compte vient d'être créé. Choisissez votre mot de passe afin d'accéder au formulaire."
//            );
//
//            context.setVariable(
//                    "url",
//                    "http://localhost:4200/create-password?email="
//                            + utilisateur.getEmail()
//                            + "&challengeId="
//                            + challenge.getChallengeId()
//            );
//
//            String html =
//                    templateEngine.process("mail-template", context);
//
//            MimeMessage mimeMessage =
//                    mailSender.createMimeMessage();
//
//            MimeMessageHelper helper =
//                    new MimeMessageHelper(mimeMessage, true, "UTF-8");
//
//            helper.setTo(utilisateur.getEmail());
//
//            helper.setSubject("Création de votre compte CodePulse");
//
//            helper.setText(html, true);
//
//            mailSender.send(mimeMessage);
//
//        }
//
//        catch (Exception e){
//
//            throw new RuntimeException(e);
//
//        }
//
//    }


    public void sendCreatePasswordEmail(
            Utilisateur utilisateur,
            CodingChallenge challenge) {

        System.out.println(
                "========== ENVOI EMAIL CREATE PASSWORD =========="
        );

        try {

            // 1. Créer le token d'activation
            String token =
                    accountActivationService.createToken(utilisateur);

            // 2. Encoder l'email pour l'URL
            String emailEncoded =
                    URLEncoder.encode(
                            utilisateur.getEmail(),
                            StandardCharsets.UTF_8
                    );

            // 3. Construire le lien complet
            String url =
                    "http://localhost:4200/create-password"
                            + "?token="
                            + token
                            + "&email="
                            + emailEncoded
                            + "&challengeId="
                            + challenge.getChallengeId();

            System.out.println(
                    "URL création mot de passe : "
                            + url
            );

            Context context =
                    new Context();

            context.setVariable(
                    "title",
                    "Bienvenue sur CodePulse"
            );

            context.setVariable(
                    "prenom",
                    utilisateur.getPrenom()
            );

            context.setVariable(
                    "message",
                    "Votre compte vient d'être créé. Choisissez votre mot de passe afin d'accéder au formulaire."
            );

            context.setVariable(
                    "challenge",
                    challenge.getTitre()
            );

            context.setVariable(
                    "url",
                    url
            );

            String html =
                    templateEngine.process(
                            "mail-template",
                            context
                    );

            MimeMessage mimeMessage =
                    mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(
                            mimeMessage,
                            true,
                            "UTF-8"
                    );

            helper.setTo(
                    utilisateur.getEmail()
            );

            helper.setSubject(
                    "Création de votre compte CodePulse"
            );

            helper.setText(
                    html,
                    true
            );

            mailSender.send(
                    mimeMessage
            );

            System.out.println(
                    "Email envoyé à : "
                            + utilisateur.getEmail()
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Erreur lors de l'envoi de l'email",
                    e
            );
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

    public void sendManualReminderEmail(
            Utilisateur utilisateur,
            CodingChallenge challenge) {

        try {

            Context context = new Context();

            context.setVariable(
                    "title",
                    "Rappel - Feedback CodePulse"
            );

            context.setVariable(
                    "prenom",
                    utilisateur.getPrenom()
            );

            context.setVariable(
                    "message",
                    "Nous vous rappelons que votre questionnaire de satisfaction n'a pas encore été soumis. Merci de prendre quelques minutes pour le compléter."
            );

            context.setVariable(
                    "challenge",
                    challenge.getTitre()
            );

            context.setVariable(
                    "url",
                    "http://localhost:4200/login?challengeId="
                            + challenge.getChallengeId()
            );

            String html =
                    templateEngine.process(
                            "mail-template",
                            context
                    );

            MimeMessage mimeMessage =
                    mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(
                            mimeMessage,
                            true,
                            "UTF-8"
                    );

            helper.setTo(
                    utilisateur.getEmail()
            );

            helper.setSubject(
                    "Rappel - Feedback CodePulse"
            );

            helper.setText(
                    html,
                    true
            );

            mailSender.send(mimeMessage);

        } catch (Exception e) {

            throw new RuntimeException(
                    "Erreur lors de l'envoi du rappel email",
                    e
            );
        }
    }

    public void sendAccountActivationEmail(
            Utilisateur utilisateur,
            String token
    ) {

        String link =
                "http://localhost:4200/create-password?token="
                        + token;

        String subject =
                "Création de votre compte CodePulse";

        String html = """
            <html>
            <body>
                <h2>Bienvenue sur CodePulse</h2>

                <p>Bonjour %s %s,</p>

                <p>
                    Un responsable a créé votre compte
                    CodePulse.
                </p>

                <p>
                    Cliquez sur le bouton ci-dessous
                    pour créer votre mot de passe :
                </p>

                <p>
                    <a href="%s"
                       style="
                       padding:12px 20px;
                       background:#2563eb;
                       color:white;
                       text-decoration:none;
                       border-radius:6px;">
                       Créer mon mot de passe
                    </a>
                </p>

                <p>
                    Ce lien est valable pendant 24 heures.
                </p>

                <p>
                    L'équipe CodePulse
                </p>
            </body>
            </html>
            """.formatted(
                utilisateur.getPrenom(),
                utilisateur.getNom(),
                link
        );


        sendHtmlEmail(
                utilisateur.getEmail(),
                subject,
                html
        );
    }

    private void sendHtmlEmail(
            String to,
            String subject,
            String html
    ) {

        try {

            MimeMessage mimeMessage =

                    mailSender.createMimeMessage();

            MimeMessageHelper helper =

                    new MimeMessageHelper(

                            mimeMessage,

                            true,

                            "UTF-8"

                    );

            helper.setTo(to);

            helper.setSubject(subject);

            helper.setText(

                    html,

                    true

            );

            mailSender.send(mimeMessage);

            System.out.println(

                    "Email envoyé avec succès à : " + to

            );

        } catch (Exception e) {

            throw new RuntimeException(

                    "Erreur lors de l'envoi de l'email à " + to,

                    e

            );

        }

    }


}