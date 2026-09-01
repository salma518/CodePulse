package com.example.CodePulse.service;

import com.example.CodePulse.dto.UserDto;
import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.entity.Utilisateur;
import com.example.CodePulse.enums.Role;
import com.example.CodePulse.repository.AccountActivationTokenRepository;
import com.example.CodePulse.repository.CodingChallengeRepository;
import com.example.CodePulse.repository.FeedbackRepository;
import com.example.CodePulse.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final CodingChallengeRepository codingChallengeRepository;
    private final FeedbackRepository feedbackRepository;
    private final AccountActivationService accountActivationService;
    private final EmailService emailService;
    private final AccountActivationTokenRepository accountActivationTokenRepository;

//    public List<UserDto> findAll() {
//
//        return utilisateurRepository.findAll()
//                .stream()
//                .map(this::toDto)
//                .toList();ac
//
//    }

    public Page<UserDto> findAll(
            int page,
            int size,
            String search,
            Role role,
            Boolean actif
    ){

        if(search==null){

            search="";

        }

        Pageable pageable =

                PageRequest.of(

                        page,

                        size,

                        Sort.by("nom")

                );

        return utilisateurRepository

                .search(search,role,actif,pageable)

                .map(this::toDto);

    }

    public UserDto findById(Long id) {

        Utilisateur utilisateur =
                utilisateurRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Utilisateur introuvable"));

        return toDto(utilisateur);

    }

    public UserDto update(Long id, UserDto dto) {

        Utilisateur utilisateur =
                utilisateurRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Utilisateur introuvable"));

        utilisateur.setNom(dto.getNom());
        utilisateur.setPrenom(dto.getPrenom());
        utilisateur.setEmail(dto.getEmail());
        utilisateur.setRole(dto.getRole());

        utilisateur =
                utilisateurRepository.save(utilisateur);

        return toDto(utilisateur);

    }

//    @Transactional
//    public void delete(Long id) {
//
//        if (!utilisateurRepository.existsById(id)) {
//
//            throw new RuntimeException("Utilisateur introuvable");
//
//        }
//        accountActivationTokenRepository.deleteByUtilisateurId(id);
//
//        utilisateurRepository.deleteById(id);
//
//    }

    @Transactional
    public void archive(Long id) {

        Utilisateur utilisateur =
                utilisateurRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Utilisateur introuvable"
                                )
                        );

        if (utilisateur.getRole() == Role.RESPONSABLE) {

            throw new RuntimeException(
                    "Impossible d'archiver le compte responsable."
            );
        }

        if (Boolean.TRUE.equals(utilisateur.getArchived())) {

            throw new RuntimeException(
                    "Cet utilisateur est déjà archivé."
            );
        }

        utilisateur.setArchived(true);
        utilisateur.setActif(false);

        utilisateurRepository.save(utilisateur);
    }

    public Page<UserDto> findArchived(
            int page,
            int size,
            String search,
            Role role
    ) {

        if (search == null) {
            search = "";
        }

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by("nom")
                );

        return utilisateurRepository
                .searchArchived(search, role, pageable)
                .map(this::toDto);
    }

    @Transactional
    public void restore(Long id) {

        Utilisateur utilisateur =
                utilisateurRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Utilisateur introuvable"
                                )
                        );

        if (!Boolean.TRUE.equals(utilisateur.getArchived())) {
            throw new RuntimeException(
                    "Cet utilisateur n'est pas archivé."
            );
        }

        utilisateur.setArchived(false);
        utilisateur.setActif(true);

        utilisateurRepository.save(utilisateur);
    }

    private UserDto toDto(Utilisateur utilisateur) {

        UserDto dto = new UserDto();

        dto.setId(utilisateur.getId());

        dto.setNom(utilisateur.getNom());

        dto.setPrenom(utilisateur.getPrenom());

        dto.setEmail(utilisateur.getEmail());

        dto.setEnabled(utilisateur.getActif());
        dto.setArchived(utilisateur.getArchived());

        dto.setFirstLogin(utilisateur.getFirstLogin());

        dto.setRole(utilisateur.getRole());
        dto.setFirstLogin(utilisateur.getFirstLogin());

        long totalChallenges =
                codingChallengeRepository.countByUtilisateurId(utilisateur.getId());

        long totalFeedbacks =
                feedbackRepository.countByUtilisateurId(utilisateur.getId());

        dto.setTotalChallenges(totalChallenges);

        dto.setTotalFeedbacks(totalFeedbacks);
        Double moyenne =
                feedbackRepository.averageNoteByUtilisateur(utilisateur.getId());
        dto.setMoyenneFeedbacks(
                moyenne != null ? moyenne : 0.0
        );

        double score =
                (dto.getMoyenneFeedbacks() / 5.0) * 60 + Math.min(totalChallenges,10) * 2 + Math.min(totalFeedbacks,10) * 2;

        dto.setPerformance(score);
        dto.setDernierChallenge(
                codingChallengeRepository
                        .findTopByUtilisateurIdOrderByDateCompletionDesc(utilisateur.getId())
                        .map(CodingChallenge::getTitre)
                        .orElse("-")
        );

        return dto;

    }

//    public List<UserDto> getCandidats(){
//        return utilisateurRepository
//                .findByRoleIn(
//                        List.of(
//                                Role.CANDIDAT,
//                                Role.COLLABORATEUR
//                        )
//                )
//                .stream()
//                .map(this::toDto)
//                .toList();
//    }

    public Page<UserDto> getCandidats(
            int page,
            int size,
            String search
    ){

        if(search == null){
            search = "";
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("nom")
        );

        return utilisateurRepository
                .searchCandidats(search, pageable)
                .map(this::toDto);

    }

    public UserDto getCurrentUser() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Utilisateur utilisateur = utilisateurRepository
                .findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        return toDto(utilisateur);
    }

    public Optional<Utilisateur> findEntityByEmail(String email){

        return utilisateurRepository.findByEmail(email);

    }

    public Utilisateur createCandidate(String nom,
                                       String prenom,
                                       String email){

        Utilisateur utilisateur = Utilisateur.builder()

                .nom(nom)

                .prenom(prenom)

                .email(email)

                .password(null)

                .actif(false)

                .firstLogin(true)

                .role(Role.CANDIDAT)

                .build();

        return utilisateurRepository.save(utilisateur);

    }

    public Utilisateur createUserByResponsable(
            String nom,
            String prenom,
            String email,
            Role role
    ) {

        if (role == Role.CANDIDAT ||
                role == Role.RESPONSABLE) {

            throw new RuntimeException(
                    "Le responsable ne peut pas créer ce type de compte."
            );
        }

        if (utilisateurRepository.findByEmail(email).isPresent()) {

            throw new RuntimeException(
                    "Cet email est déjà utilisé."
            );
        }

        Utilisateur utilisateur =
                Utilisateur.builder()
                        .nom(nom)
                        .prenom(prenom)
                        .email(email)
                        .password(null)
                        .actif(false)
                        .firstLogin(true)
                        .role(role)
                        .build();

        utilisateur =
                utilisateurRepository.save(utilisateur);

        String token =
                accountActivationService.createToken(
                        utilisateur
                );

        emailService.sendAccountActivationEmail(
                utilisateur,
                token
        );

        return utilisateur;
    }

    public void toggleActivation(Long id) {

        Utilisateur utilisateur =
                utilisateurRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Utilisateur introuvable"
                                )
                        );

        if (utilisateur.getRole() == Role.RESPONSABLE) {

            throw new RuntimeException(
                    "Impossible de désactiver un responsable."
            );
        }

        utilisateur.setActif(
                !Boolean.TRUE.equals(
                        utilisateur.getActif()
                )
        );

        utilisateurRepository.save(utilisateur);
    }

}