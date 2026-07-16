package com.example.CodePulse.repository;


import com.example.CodePulse.entity.QuestionFeedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionFeedbackRepository extends JpaRepository<QuestionFeedback, Long> {
}
