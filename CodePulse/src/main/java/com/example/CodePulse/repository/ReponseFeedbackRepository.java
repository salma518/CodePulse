package com.example.CodePulse.repository;


import com.example.CodePulse.entity.ReponseFeedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReponseFeedbackRepository extends JpaRepository<ReponseFeedback, Long> {
}
