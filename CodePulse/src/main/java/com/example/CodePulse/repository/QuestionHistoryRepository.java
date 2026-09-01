package com.example.CodePulse.repository;

import com.example.CodePulse.entity.QuestionHistory;
import com.example.CodePulse.enums.QuestionAction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface QuestionHistoryRepository
        extends JpaRepository<QuestionHistory, Long> {

    Page<QuestionHistory> findAllByOrderByDateActionDesc(
            Pageable pageable
    );

    Page<QuestionHistory> findByActionOrderByDateActionDesc(
            QuestionAction action,
            Pageable pageable
    );

    Page<QuestionHistory> findByUtilisateurIdOrderByDateActionDesc(
            Long utilisateurId,
            Pageable pageable
    );

    // ============================================================
    // RECHERCHE DANS L'HISTORIQUE
    // ============================================================

    @Query("""
        SELECT h
        FROM QuestionHistory h
        WHERE
            LOWER(COALESCE(h.questionTextAvant, ''))
                LIKE LOWER(CONCAT('%', :search, '%'))
            OR
            LOWER(COALESCE(h.questionTextApres, ''))
                LIKE LOWER(CONCAT('%', :search, '%'))
        ORDER BY h.dateAction DESC
    """)
    Page<QuestionHistory> search(
            @Param("search") String search,
            Pageable pageable
    );

    // ============================================================
    // RECHERCHE + FILTRE ACTION
    // ============================================================

    @Query("""
        SELECT h
        FROM QuestionHistory h
        WHERE
            h.action = :action
            AND
            (
                LOWER(COALESCE(h.questionTextAvant, ''))
                    LIKE LOWER(CONCAT('%', :search, '%'))
                OR
                LOWER(COALESCE(h.questionTextApres, ''))
                    LIKE LOWER(CONCAT('%', :search, '%'))
            )
        ORDER BY h.dateAction DESC
    """)
    Page<QuestionHistory> searchByAction(
            @Param("search") String search,
            @Param("action") QuestionAction action,
            Pageable pageable
    );
}