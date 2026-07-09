package com.example.CodePulse.repository;

import com.example.CodePulse.entity.CodingChallenge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CodingChallengeRepository extends JpaRepository<CodingChallenge, Long> {
}
