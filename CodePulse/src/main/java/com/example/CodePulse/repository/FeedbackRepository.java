package com.example.CodePulse.repository;

import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.entity.Feedback;
import com.example.CodePulse.entity.Utilisateur;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    Optional<Feedback> findByUtilisateurIdAndChallengeId(Long utilisateurId, Long challengeId);
    List<Feedback> findByChallengeId(Long challengeId);
    List<Feedback> findByUtilisateurId(Long utilisateurId);

    //Optional<Feedback> findByUtilisateurIAndChallenge(CodingChallenge challenge, Pageable pageable);
    // Optional<Feedback> findByUtilisateurAndChallenge(Utilisateur utilisateur, CodingChallenge challenge);

}
