package com.example.CodePulse.repository;

import com.example.CodePulse.entity.CodingChallenge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CodingChallengeRepository extends JpaRepository<CodingChallenge, Long> {

    Optional<CodingChallenge> findByChallengeId(Long challengeId);

    List<CodingChallenge> findAll();
}
