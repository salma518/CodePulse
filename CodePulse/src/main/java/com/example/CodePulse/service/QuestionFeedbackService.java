package com.example.CodePulse.service;

import com.example.CodePulse.dto.QuestionFeedbackDto;
import com.example.CodePulse.dto.QuestionReponseAdminDto;
import com.example.CodePulse.entity.Feedback;
import com.example.CodePulse.entity.QuestionFeedback;
import com.example.CodePulse.entity.ReponseFeedback;
import com.example.CodePulse.entity.Utilisateur;
import com.example.CodePulse.enums.QuestionAction;
import com.example.CodePulse.enums.TypeQuestion;
import com.example.CodePulse.repository.QuestionFeedbackRepository;
import com.example.CodePulse.repository.ReponseFeedbackRepository;
import com.example.CodePulse.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionFeedbackService {

    private final QuestionFeedbackRepository repository;

    private final QuestionHistoryService questionHistoryService;

    private final UtilisateurRepository utilisateurRepository;
    private final ReponseFeedbackRepository reponseFeedbackRepository;



    // UTILISATEUR CONNECTÉ
    private Utilisateur getUtilisateurConnecte() {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        return utilisateurRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Utilisateur connecté introuvable"
                        )
                );
    }

    // CREATe
    public QuestionFeedbackDto create(
            QuestionFeedbackDto dto
    ) {

        QuestionFeedback question =
                new QuestionFeedback();

        question.setLibelle(
                dto.getLibelle()
        );

        question.setType(
                dto.getType()
        );

        question.setObligatoire(
                dto.getObligatoire()
        );

        question =
                repository.save(question);

        dto.setId(
                question.getId()
        );

        return dto;
    }

    // FIND ALL
    public List<QuestionFeedbackDto> findAll() {

        return repository
                .findByArchivedFalse()
                .stream()
                .map(this::toDto)
                .toList();
    }

    // FIND BY ID
    public QuestionFeedbackDto findById(Long id) {

        return toDto(

                repository
                        .findById(id)

                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Question introuvable"
                                )
                        )
        );
    }

    // Archived
    public void delete(Long id) {
        archive(id);
    }

    private QuestionFeedbackDto toDto(QuestionFeedback q) {

        QuestionFeedbackDto dto =
                new QuestionFeedbackDto();

        dto.setId(
                q.getId()
        );

        dto.setLibelle(
                q.getLibelle()
        );

        dto.setType(
                q.getType()
        );

        dto.setObligatoire(
                q.getObligatoire()
        );

        dto.setArchived(
                q.getArchived()
        );

        dto.setDeletable(
                !repository.hasResponses(
                        q.getId()
                )
        );

        return dto;
    }

    // RANDOM QUESTIONS
    public List<QuestionFeedbackDto> getRandomQuestions() {

        List<QuestionFeedback> notes =
                repository
                        .findByTypeAndArchivedFalse(
                                TypeQuestion.NOTE
                        );

        List<QuestionFeedback> choix =
                repository
                        .findByTypeAndArchivedFalse(
                                TypeQuestion.CHOIX
                        );

        List<QuestionFeedback> textes =
                repository
                        .findByTypeAndArchivedFalse(
                                TypeQuestion.TEXTE
                        );

        Collections.shuffle(notes);

        Collections.shuffle(choix);

        Collections.shuffle(textes);

        List<QuestionFeedback> resultat =
                new ArrayList<>();

        resultat.addAll(
                notes.stream()
                        .limit(3)
                        .toList()
        );

        resultat.addAll(
                choix.stream()
                        .limit(3)
                        .toList()
        );

        resultat.addAll(
                textes.stream()
                        .limit(2)
                        .toList()
        );

        Collections.shuffle(resultat);

        return resultat
                .stream()
                .map(this::toDto)
                .toList();
    }

    // QUESTIONS PAGINÉES
    public Page<QuestionFeedbackDto> getQuestions(
            int page,
            int size,
            String search,
            Boolean archived
    ) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by("id").descending()
                );

        if (search == null) {
            search = "";
        }

        Page<QuestionFeedback> pageEntity;

        if (archived == null) {

            pageEntity =
                    repository
                            .findByLibelleContainingIgnoreCase(
                                    search,
                                    pageable
                            );

        } else {

            pageEntity =
                    repository
                            .findByArchivedAndLibelleContainingIgnoreCase(
                                    archived,
                                    search,
                                    pageable
                            );
        }

        return pageEntity.map(
                this::toDto
        );
    }

    public QuestionFeedback add(
            QuestionFeedbackDto dto
    ) {
        Utilisateur utilisateur =
                getUtilisateurConnecte();

        QuestionFeedback question =
                QuestionFeedback.builder()
                        .libelle(
                                dto.getLibelle()
                        )
                        .type(
                                dto.getType()
                        )
                        .obligatoire(
                                dto.getObligatoire()
                        )
                        .archived(false)
                        .build();
        question =
                repository.save(
                        question
                );
        questionHistoryService.enregistrer(

                question.getId(),

                null,

                question.getLibelle(),

                QuestionAction.CREATION,

                utilisateur
        );
        return question;
    }

    // UPDATE
    public QuestionFeedback update(
            Long id,
            QuestionFeedbackDto dto
    ) {
        Utilisateur utilisateur =
                getUtilisateurConnecte();

        QuestionFeedback q =
                repository
                        .findById(id)

                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Question introuvable"
                                )
                        );

        String ancienneQuestion =
                q.getLibelle();

        q.setLibelle(
                dto.getLibelle()
        );

        q.setObligatoire(
                dto.getObligatoire()
        );

        q =
                repository.save(
                        q
                );

        questionHistoryService.enregistrer(

                q.getId(),

                ancienneQuestion,

                q.getLibelle(),

                QuestionAction.MODIFICATION,

                utilisateur
        );


        return q;
    }

    public void archive(Long id) {
        Utilisateur utilisateur =
                getUtilisateurConnecte();
        QuestionFeedback q =
                repository
                        .findById(id)

                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Question introuvable"
                                )
                        );

        if (Boolean.TRUE.equals(
                q.getArchived()
        )) {

            throw new RuntimeException(
                    "Cette question est déjà archivée."
            );
        }


        // --------------------------------------------------------
        // 4. Sauvegarder texte avant
        // --------------------------------------------------------

        String ancienneQuestion =
                q.getLibelle();


        // --------------------------------------------------------
        // 5. Archiver
        // --------------------------------------------------------

        q.setArchived(true);


        // --------------------------------------------------------
        // 6. Sauvegarder
        // --------------------------------------------------------

        q =
                repository.save(
                        q
                );


        // --------------------------------------------------------
        // 7. Historique ARCHIVAGE
        // --------------------------------------------------------
        //
        // Le texte de la question ne change pas.
        //
        // Avant = question
        // Après = question
        //
        // --------------------------------------------------------

        questionHistoryService.enregistrer(

                q.getId(),

                ancienneQuestion,

                q.getLibelle(),

                QuestionAction.ARCHIVAGE,

                utilisateur
        );
    }

    // RESTORE
    public void restore(Long id) {

        QuestionFeedback q =
                repository
                        .findById(id)

                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Question introuvable"
                                )
                        );

        q.setArchived(false);

        repository.save(q);
    }

    // SUPPRESSION
    public void deleteD(Long id) {
        Utilisateur utilisateur =
                getUtilisateurConnecte();
        QuestionFeedback q =
                repository
                        .findById(id)

                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Question introuvable"
                                )
                        );
        if (repository.hasResponses(id)) {

            throw new RuntimeException(
                    "Impossible de supprimer cette question " +
                            "car elle possède déjà des réponses."
            );
        }
        String questionSupprimee =
                q.getLibelle();

        questionHistoryService.enregistrer(

                q.getId(),

                questionSupprimee,

                null,

                QuestionAction.SUPPRESSION,

                utilisateur
        );
        repository.delete(q);
    }

    @Transactional(readOnly = true)
    public List<QuestionReponseAdminDto> getReponsesByQuestion(Long questionId) {

        QuestionFeedback question = repository
                .findById(questionId)
                .orElseThrow(() ->
                        new RuntimeException("Question introuvable")
                );

        List<ReponseFeedback> reponses =
                reponseFeedbackRepository.findByQuestionId(questionId);

        return reponses.stream()
                .map(reponse -> {

                    Feedback feedback = reponse.getFeedback();

                    Utilisateur candidat = feedback.getUtilisateur();

                    return QuestionReponseAdminDto.builder()

                            .reponseId(
                                    reponse.getId()
                            )

                            .questionId(
                                    question.getId()
                            )

                            // IMPORTANT :
                            // ancienne formulation réellement utilisée
                            .questionAvant(
                                    reponse.getQuestionTexte()
                            )

                            // formulation actuelle
                            .questionActuelle(
                                    question.getLibelle()
                            )

                            .valeur(
                                    reponse.getValeur()
                            )

                            .type(
                                    question.getType().name()
                            )

                            .feedbackId(
                                    feedback.getId()
                            )

                            .feedback(
                                    feedback.getChallenge().getTitre()
                            )

                            .candidatId(
                                    candidat.getId()
                            )

                            .candidat(
                                    candidat.getPrenom()
                                            + " "
                                            + candidat.getNom()
                            )

                            .email(
                                    candidat.getEmail()
                            )

                            .build();

                })
                .toList();
    }
}