package com.example.CodePulse.repository;


import com.example.CodePulse.entity.ReponseFeedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReponseFeedbackRepository extends JpaRepository<ReponseFeedback, Long> {

    List<ReponseFeedback> findByFeedbackId(Long feedbackId);

    List<ReponseFeedback> findByQuestionId(Long questionId);
}
