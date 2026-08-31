package com.example.CodePulse.service;

import com.example.CodePulse.dto.CodingChallengeDto;
import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.entity.Utilisateur;
import com.example.CodePulse.repository.CodingChallengeRepository;
import com.example.CodePulse.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CodingChallengeService {

    private final CodingChallengeRepository repository;
    private final UtilisateurRepository utilisateurRepository;

//    public List<CodingChallengeDto> findAll() {
//        return repository.findAll()
//                .stream()
//                .map(this::toDto)
//                .toList();
//    }

    public Page<CodingChallengeDto> findAll(Pageable pageable){
        return repository.findAll(pageable)
                .map(this::toDto);
    }

    public Page<CodingChallengeDto> search(String keyword, Pageable pageable){

        return repository
                .findByTitreContainingIgnoreCaseOrDescriptionContainingIgnoreCaseOrTagContainingIgnoreCase(
                        keyword,
                        keyword,
                        keyword,
                        pageable
                )
                .map(this::toDto);
    }

    public CodingChallengeDto findById(Long id) {

        CodingChallenge challenge = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Challenge introuvable"));

        return toDto(challenge);
    }

    public CodingChallenge save(CodingChallenge challenge) {
        return repository.save(challenge);
    }

    public CodingChallenge update(Long id, CodingChallenge challenge) {

        CodingChallenge c = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Challenge introuvable"));

        c.setChallengeId(challenge.getChallengeId());
        c.setTitre(challenge.getTitre());
        c.setDescription(challenge.getDescription());
        c.setTag(challenge.getTag());
        c.setDuree(challenge.getDuree());
        c.setCodeUrl(challenge.getCodeUrl());
        c.setParameter(challenge.getParameter());
        c.setScore(challenge.getScore());
        c.setDateCompletion(challenge.getDateCompletion());

        return repository.save(c);
    }

    private CodingChallengeDto toDto(CodingChallenge challenge) {

        CodingChallengeDto dto = new CodingChallengeDto();

        dto.setId(challenge.getChallengeId());
        dto.setTitre(challenge.getTitre());
        dto.setDescription(challenge.getDescription());
        dto.setTag(challenge.getTag());
        dto.setDuree(challenge.getDuree());
        dto.setCodeUrl(challenge.getCodeUrl());
        dto.setParameter(challenge.getParameter());
        dto.setDateCompletion(challenge.getDateCompletion());

        return dto;
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<CodingChallengeDto> getMyChallenges() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        Utilisateur utilisateur =
                utilisateurRepository.findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException("Utilisateur introuvable"));

        return repository
                .findByUtilisateurId(utilisateur.getId())
                .stream()
                .map(this::toDto)
                .toList();
    }
}