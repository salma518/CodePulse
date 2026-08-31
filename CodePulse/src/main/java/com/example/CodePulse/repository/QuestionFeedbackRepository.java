package com.example.CodePulse.repository;


import com.example.CodePulse.entity.QuestionFeedback;
import com.example.CodePulse.enums.TypeQuestion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionFeedbackRepository extends JpaRepository<QuestionFeedback, Long> {

    List<QuestionFeedback> findByTypeAndArchivedFalse(TypeQuestion type);

    List<QuestionFeedback> findByArchivedFalse();

    long countByArchivedFalse();

    long countByArchivedTrue();
    Page<QuestionFeedback>
    findByArchived(Boolean archived, Pageable pageable);

    Page<QuestionFeedback>
    findByLibelleContainingIgnoreCase(String keyword,
                                      Pageable pageable);

    Page<QuestionFeedback>
    findByArchivedAndLibelleContainingIgnoreCase(
            Boolean archived,
            String keyword,
            Pageable pageable
    );

    @Query("""
SELECT COUNT(r) > 0
FROM ReponseFeedback r
WHERE r.question.id = :id
""")
    boolean hasResponses(Long id);

    //@Query(value = "SELECT * FROM question_feedback ORDER BY RANDOM() LIMIT  5", nativeQuery = true)
    //List<QuestionFeedback> findRandomQuestions();
}
