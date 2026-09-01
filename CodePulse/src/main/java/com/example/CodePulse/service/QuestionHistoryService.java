package com.example.CodePulse.service;

import com.example.CodePulse.dto.QuestionHistoryDto;
import com.example.CodePulse.entity.QuestionHistory;
import com.example.CodePulse.entity.Utilisateur;
import com.example.CodePulse.enums.QuestionAction;
import com.example.CodePulse.repository.QuestionHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class QuestionHistoryService {

    private final QuestionHistoryRepository historyRepository;

    // ENREGISTRER UNE ACTION
    public void enregistrer(
            Long questionId,
            String questionTextAvant,
            String questionTextApres,
            QuestionAction action,
            Utilisateur utilisateur
    ) {

        QuestionHistory history =
                QuestionHistory.builder()

                        .questionId(questionId)

                        .questionTextAvant(
                                questionTextAvant
                        )

                        .questionTextApres(
                                questionTextApres
                        )

                        .action(action)

                        .utilisateur(utilisateur)

                        .dateAction(
                                LocalDateTime.now()
                        )

                        .build();

        historyRepository.save(history);
    }

//    // TOUT L'HISTORIQUE
//    public Page<QuestionHistoryDto> findAll(
//            int page,
//            int size
//    ) {
//
//        Pageable pageable =
//                PageRequest.of(
//                        page,
//                        size,
//                        Sort.by(
//                                Sort.Direction.DESC,
//                                "dateAction"
//                        )
//                );
//
//        return historyRepository
//                .findAllByOrderByDateActionDesc(pageable)
//                .map(this::toDto);
//    }
//
//    // HISTORIQUE PAR ACTION
//    public Page<QuestionHistoryDto> findByAction(
//            QuestionAction action,
//            int page,
//            int size
//    ) {
//
//        Pageable pageable =
//                PageRequest.of(
//                        page,
//                        size,
//                        Sort.by(
//                                Sort.Direction.DESC,
//                                "dateAction"
//                        )
//                );
//
//        return historyRepository
//                .findByActionOrderByDateActionDesc(
//                        action,
//                        pageable
//                )
//                .map(this::toDto);
//    }


    // ============================================================
// TOUT L'HISTORIQUE
// ============================================================

    public Page<QuestionHistoryDto> findAll(
            int page,
            int size
    ) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(
                                Sort.Direction.DESC,
                                "dateAction"
                        )
                );

        return historyRepository
                .findAllByOrderByDateActionDesc(pageable)
                .map(this::toDto);
    }


// ============================================================
// HISTORIQUE PAR ACTION
// ============================================================

    public Page<QuestionHistoryDto> findByAction(
            QuestionAction action,
            int page,
            int size
    ) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(
                                Sort.Direction.DESC,
                                "dateAction"
                        )
                );

        return historyRepository
                .findByActionOrderByDateActionDesc(
                        action,
                        pageable
                )
                .map(this::toDto);
    }


// ============================================================
// RECHERCHE
// ============================================================

    public Page<QuestionHistoryDto> search(
            String search,
            int page,
            int size
    ) {

        if (search == null) {
            search = "";
        }

        search = search.trim();

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(
                                Sort.Direction.DESC,
                                "dateAction"
                        )
                );

        return historyRepository
                .search(search, pageable)
                .map(this::toDto);
    }


// ============================================================
// RECHERCHE + ACTION
// ============================================================

    public Page<QuestionHistoryDto> searchByAction(
            String search,
            QuestionAction action,
            int page,
            int size
    ) {

        if (search == null) {
            search = "";
        }

        search = search.trim();

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(
                                Sort.Direction.DESC,
                                "dateAction"
                        )
                );

        return historyRepository
                .searchByAction(
                        search,
                        action,
                        pageable
                )
                .map(this::toDto);
    }

    // HISTORIQUE PAR UTILISATEUR
    public Page<QuestionHistoryDto> findByUtilisateur(
            Long utilisateurId,
            int page,
            int size
    ) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(
                                Sort.Direction.DESC,
                                "dateAction"
                        )
                );

        return historyRepository
                .findByUtilisateurIdOrderByDateActionDesc(
                        utilisateurId,
                        pageable
                )
                .map(this::toDto);
    }

    private QuestionHistoryDto toDto(
            QuestionHistory history
    ) {

        Utilisateur user =
                history.getUtilisateur();

        return QuestionHistoryDto.builder()

                .id(history.getId())

                .questionId(
                        history.getQuestionId()
                )

                .questionTextAvant(
                        history.getQuestionTextAvant()
                )

                .questionTextApres(
                        history.getQuestionTextApres()
                )

                .action(
                        history.getAction()
                )

                .utilisateurId(
                        user.getId()
                )

                .utilisateurNom(
                        user.getNom()
                )

                .utilisateurPrenom(
                        user.getPrenom()
                )

                .utilisateurEmail(
                        user.getEmail()
                )

                .dateAction(
                        history.getDateAction()
                )

                .build();
    }
}