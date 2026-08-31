package com.example.CodePulse.repository;

import com.example.CodePulse.entity.QuestionHistory;
import com.example.CodePulse.enums.QuestionAction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionHistoryRepository
        extends JpaRepository<QuestionHistory, Long> {

    Page<QuestionHistory> findAllByOrderByDateActionDesc(Pageable pageable);

    Page<QuestionHistory> findByActionOrderByDateActionDesc(
            QuestionAction action,
            Pageable pageable
    );

    Page<QuestionHistory> findByUtilisateurIdOrderByDateActionDesc(
            Long utilisateurId,
            Pageable pageable
    );
}