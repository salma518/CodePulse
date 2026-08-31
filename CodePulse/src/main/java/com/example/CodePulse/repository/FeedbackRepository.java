package com.example.CodePulse.repository;

import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.entity.Feedback;
import com.example.CodePulse.entity.Utilisateur;
import com.example.CodePulse.enums.StatutFeedback;
import jakarta.persistence.Entity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    Optional<Feedback> findByUtilisateurIdAndChallengeId(Long utilisateurId, Long challengeId);
    List<Feedback> findByChallengeId(Long challengeId);
    List<Feedback> findByUtilisateurId(Long utilisateurId);

    @EntityGraph(attributePaths = {
            "challenge",
            "utilisateur"
    })
    Page<Feedback> findByUtilisateurId(
            Long utilisateurId,
            Pageable pageable
    );

    @EntityGraph(attributePaths = {
            "challenge",
            "utilisateur"
    })
    Page<Feedback> findByUtilisateurIdAndStatut(
            Long utilisateurId,
            StatutFeedback statut,
            Pageable pageable
    );
    @EntityGraph(attributePaths = {
            "challenge",
            "utilisateur"
    })
    @Query("""
SELECT f
FROM Feedback f
WHERE f.utilisateur.id = :id
AND (
      :search = ''
      OR LOWER(f.challenge.titre) LIKE LOWER(CONCAT('%', :search, '%'))
      OR LOWER(COALESCE(f.commentaire,'')) LIKE LOWER(CONCAT('%', :search, '%'))
)
ORDER BY f.createdAt DESC
""")
    Page<Feedback> searchByUtilisateur(
            @Param("id") Long id,
            @Param("search") String search,
            Pageable pageable
    );

    Optional<Feedback> findByUtilisateurAndChallenge(
            Utilisateur utilisateur,
            CodingChallenge challenge
    );

    List<Feedback> findByStatut(StatutFeedback statut);

    List<Feedback> findByUtilisateurNomContainingIgnoreCase(String nom);

    @EntityGraph(attributePaths = {
            "utilisateur",
            "challenge",
            "reponses",
            "reponses.question"
    })
    Optional<Feedback> findWithDetailsById(Long id);


    long count();

    @Query("""
            SELECT AVG (f.noteGlobale)
            FROM Feedback f
            """)
    Double averageNote();

    long countByCreatedAtAfter(LocalDateTime date);

    long countByStatut(StatutFeedback statut);

    long countByUtilisateurId(Long utilisateurId);
    @Query("""
            SELECT AVG (f.noteGlobale)
            FROM Feedback f
            WHERE f.utilisateur.id = :id
            """)
    Double averageNoteByUtilisateur(Long id);

    List<Feedback> findTop5ByOrderByCreatedAtDesc();

    @Query("""
            SELECT DATE(f.createdAt), COUNT(f)
            FROM Feedback f
            GROUP BY DATE(f.createdAt)
            ORDER BY DATE(f.createdAt)
            """)
    List<Object[]> getFeedbackEvolution();


    @Query("""
            SELECT f
            FROM Feedback f
            JOIN f.utilisateur u
            JOIN f.challenge c
            WHERE
            (:search IS NULL
             OR :search = ''
             OR lower(u.nom) LIKE lower(concat('%',:search,'%'))
             OR lower(u.prenom) LIKE lower(concat('%',:search,'%'))
             OR lower(c.titre) LIKE lower(concat('%',:search,'%')))
            AND
            (:statut IS NULL OR f.statut = :statut)
            ORDER BY f.createdAt DESC
            """)
    List<Feedback> search(String search,
                          StatutFeedback statut);

    Page<Feedback> findByUtilisateurNomContainingIgnoreCaseOrUtilisateurPrenomContainingIgnoreCaseOrChallengeTitreContainingIgnoreCase(

            String nom,
            String prenom,
            String challenge,
            Pageable pageable

    );



    @EntityGraph(attributePaths = {
            "utilisateur",
            "reponses",
            "reponses.question"
    })
    Optional<Feedback> findWithReponsesById(Long id);


    @Query("""

            SELECT f

            FROM Feedback f

            JOIN f.utilisateur c

            WHERE

            (:search IS NULL
            OR LOWER(c.nom) LIKE LOWER(CONCAT('%',:search,'%'))
            OR LOWER(c.prenom) LIKE LOWER(CONCAT('%',:search,'%'))
            OR LOWER(c.email) LIKE LOWER(CONCAT('%',:search,'%')))

            AND

            (:statut IS NULL OR f.statut=:statut)

 

            """)
    Page<Feedback> search(

            @Param("search")
            String search,

            @Param("statut")
            StatutFeedback statut,

            Pageable pageable

    );

//    @Query("""
//    SELECT f
//    FROM Feedback f
//    JOIN FETCH f.challenge c
//    JOIN FETCH f.utilisateur u
//    WHERE f.statut IN :statuts
//""")
//    List<Feedback> findFeedbacksForReminder(
//            @Param("statuts") List<StatutFeedback> statuts
//    );

    @Query("""
    SELECT c
    FROM CodingChallenge c
    JOIN FETCH c.utilisateur u
""")
    List<CodingChallenge> findAllChallengesWithUtilisateur();



}


