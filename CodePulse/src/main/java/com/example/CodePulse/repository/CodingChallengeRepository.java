package com.example.CodePulse.repository;

import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.enums.StatutFeedback;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CodingChallengeRepository extends JpaRepository<CodingChallenge, Long> {

    Optional<CodingChallenge> findByChallengeId(Long challengeId);
     @Query("""
            SELECT AVG (c.score)
            FROM CodingChallenge c
            WHERE c.score IS NOT NULL""")
    Double averageScore();

    long countByUtilisateurId(Long utilisateurId);

    List<CodingChallenge> findByUtilisateurId(Long utilisateurId);

    long count();
    CodingChallenge findTopByOrderByDateCompletionDesc();

    Page<CodingChallenge> findByTitreContainingIgnoreCaseOrDescriptionContainingIgnoreCaseOrTagContainingIgnoreCase(
            String titre,
            String description,
            String tag,
            Pageable pageable);

    Optional<CodingChallenge> findTopByUtilisateurIdOrderByDateCompletionDesc(Long utilisateurId);
//    Optional<CodingChallenge> findTopByUtilisateurIdOrderByDateCompletionDureeDesc(Long utilisateurId);
    

    @EntityGraph(attributePaths = {
            "utilisateur"
    })
    List<CodingChallenge> findAllByOrderByDateCompletionDesc();
}
