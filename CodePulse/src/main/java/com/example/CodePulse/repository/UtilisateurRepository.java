package com.example.CodePulse.repository;

import com.example.CodePulse.entity.QuestionFeedback;
import com.example.CodePulse.entity.Utilisateur;
import com.example.CodePulse.enums.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    Optional<Utilisateur> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Utilisateur> findByRoleIn(List<Role> roles);


    long countByRole(Role role);


    @Query("""

SELECT u

FROM Utilisateur u

WHERE

u.role IN (
com.example.CodePulse.enums.Role.CANDIDAT,
com.example.CodePulse.enums.Role.COLLABORATEUR
)

AND (

LOWER(u.nom) LIKE LOWER(CONCAT('%',:search,'%'))

OR LOWER(u.prenom) LIKE LOWER(CONCAT('%',:search,'%'))

OR LOWER(u.email) LIKE LOWER(CONCAT('%',:search,'%'))

)

""")
    Page<Utilisateur> searchCandidats(

            @Param("search") String search,
            Pageable pageable

    );

//    @Query("""
//
//SELECT u
//
//FROM Utilisateur u
//
//WHERE
//
//(
//
//LOWER(u.nom) LIKE LOWER(CONCAT('%',:search,'%'))
//
//OR
//
//LOWER(u.prenom) LIKE LOWER(CONCAT('%',:search,'%'))
//
//OR
//
//LOWER(u.email) LIKE LOWER(CONCAT('%',:search,'%'))
//
//)
//
//AND
//
//(
//
//:role IS NULL
//
//OR u.role=:role
//
//)
//
//""")
//    Page<Utilisateur> search(
//
//            @Param("search") String search,
//
//            @Param("role") Role role,
//
//            Pageable pageable
//
//    );


    @Query("""
SELECT u
FROM Utilisateur u
WHERE
u.archived = false
AND (
    :actif IS NULL 
    OR u.actif = :actif
)
AND
(
    LOWER(u.nom) LIKE LOWER(CONCAT('%', :search, '%'))
    OR LOWER(u.prenom) LIKE LOWER(CONCAT('%', :search, '%'))
    OR LOWER(u.email) LIKE LOWER(CONCAT('%', :search, '%'))
)
AND
(
    :role IS NULL
    OR u.role = :role
)
""")
    Page<Utilisateur> search(
            @Param("search") String search,
            @Param("role") Role role,
            @Param("actif") Boolean actif,
            Pageable pageable
    );

    @Query("""
SELECT u
FROM Utilisateur u
WHERE
u.archived = true
AND
(
    LOWER(u.nom) LIKE LOWER(CONCAT('%', :search, '%'))
    OR LOWER(u.prenom) LIKE LOWER(CONCAT('%', :search, '%'))
    OR LOWER(u.email) LIKE LOWER(CONCAT('%', :search, '%'))
)
AND
(
    :role IS NULL
    OR u.role = :role
)
""")
    Page<Utilisateur> searchArchived(
            @Param("search") String search,
            @Param("role") Role role,
            Pageable pageable
    );
}
