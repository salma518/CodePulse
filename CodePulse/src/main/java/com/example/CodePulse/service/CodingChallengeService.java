package com.example.CodePulse.service;

import com.example.CodePulse.dto.CodingChallengeDto;
import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.repository.CodingChallengeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CodingChallengeService {

    private final CodingChallengeRepository repository;

    public List<CodingChallengeDto> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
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
}