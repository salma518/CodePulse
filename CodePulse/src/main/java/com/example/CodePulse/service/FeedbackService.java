package com.example.CodePulse.service;

import com.example.CodePulse.dto.FeedbackAccessDto;
import com.example.CodePulse.dto.FeedbackDto;
import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.entity.Feedback;
import com.example.CodePulse.entity.Utilisateur;
import com.example.CodePulse.enums.Role;
import com.example.CodePulse.repository.CodingChallengeRepository;
import com.example.CodePulse.repository.FeedbackRepository;
import com.example.CodePulse.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;



import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final CodingChallengeRepository challengeRepository;



    // Créer un feedback
    public FeedbackDto create(FeedbackDto dto){

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        Utilisateur utilisateur = utilisateurRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Utilisateur introuvable"));

        // Vérification rôle

        if(utilisateur.getRole()!= Role.CANDIDAT
                &&
                utilisateur.getRole()!= Role.COLLABORATEUR){

            throw new RuntimeException(
                    "Seuls les candidats et collaborateurs peuvent envoyer un feedback");
        }

        CodingChallenge challenge =
                challengeRepository.findByChallengeId(dto.getChallengeId())
                        .orElseThrow(()->
                                new RuntimeException("Challenge introuvable"));

        // Vérifier propriétaire

        if(challenge.getUtilisateur()==null
                ||
                !challenge.getUtilisateur().getId().equals(utilisateur.getId())){

            throw new RuntimeException(
                    "Vous ne pouvez pas répondre à ce challenge");
        }

        // Vérifier doublon

        if(feedbackRepository.findByUtilisateurIdAndChallengeId(
                utilisateur.getId(),
                challenge.getId()).isPresent()){

            throw new RuntimeException(
                    "Vous avez déjà répondu à ce challenge");
        }

        Feedback feedback=new Feedback();

        feedback.setUtilisateur(utilisateur);

        feedback.setChallenge(challenge);

        feedback.setCommentaire(dto.getCommentaire());

        feedback.setNoteGlobale(dto.getNoteGlobale());

        feedback.setStatut(dto.getStatut());

        feedback.setCreatedAt(LocalDateTime.now());

        feedback=feedbackRepository.save(feedback);

        FeedbackDto response=new FeedbackDto();

        response.setId(feedback.getId());

        response.setCommentaire(feedback.getCommentaire());

        response.setNoteGlobale(feedback.getNoteGlobale());

        response.setStatut(feedback.getStatut());

        response.setChallengeId(challenge.getChallengeId());

        return response;

    }

    // Tous les feedbacks
    public List<FeedbackDto> findAll() {

        return feedbackRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();

    }

    // Feedback par ID
    public FeedbackDto findById(Long id) {

        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback introuvable"));

        return toDto(feedback);

    }

    // Feedback par Challenge
    public List<FeedbackDto> findByChallenge(Long challengeId) {

        return feedbackRepository.findByChallengeId(challengeId)
                .stream()
                .map(this::toDto)
                .toList();

    }

    // Feedback par Utilisateur
    public List<FeedbackDto> findByUtilisateur(Long utilisateurId) {

        return feedbackRepository.findByUtilisateurId(utilisateurId)
                .stream()
                .map(this::toDto)
                .toList();

    }


    // Suppression
    public void delete(Long id) {

        feedbackRepository.deleteById(id);

    }


    // Mapping Entity -> DTO
    private FeedbackDto toDto(Feedback feedback) {

        FeedbackDto dto = new FeedbackDto();

        dto.setId(feedback.getId());
        dto.setNoteGlobale(feedback.getNoteGlobale());
        dto.setCommentaire(feedback.getCommentaire());
        dto.setCreatedAt(feedback.getCreatedAt());
        dto.setStatut(feedback.getStatut());
        dto.setChallengeId(feedback.getChallenge().getId());

        return dto;

    }

    public FeedbackAccessDto checkAccess(Long challengeId){

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Utilisateur introuvable"));

        CodingChallenge challenge = challengeRepository
                .findByChallengeId(challengeId)
                .orElseThrow(() ->
                        new RuntimeException("Challenge introuvable"));

        FeedbackAccessDto dto = new FeedbackAccessDto();

        // Le challenge appartient-il à cet utilisateur ?
        if(challenge.getUtilisateur() == null
                || !challenge.getUtilisateur().getId().equals(utilisateur.getId())){

            dto.setAuthorized(false);
            dto.setAlreadySubmitted(false);

            return dto;
        }

        dto.setAuthorized(true);

        boolean dejaRepondu =
                feedbackRepository.findByUtilisateurIdAndChallengeId(
                                utilisateur.getId(),
                                challenge.getId())
                        .isPresent();

        dto.setAlreadySubmitted(dejaRepondu);

        return dto;

    }

}