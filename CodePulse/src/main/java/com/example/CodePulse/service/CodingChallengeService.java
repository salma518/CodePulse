package com.example.CodePulse.service;


import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.repository.CodingChallengeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CodingChallengeService {

    private final CodingChallengeRepository repository;

    public List<CodingChallenge> findAll(){

        return repository.findAll();

    }

    public CodingChallenge findById(Long id){

        return repository.findById(id)
                .orElseThrow();

    }

    public CodingChallenge save(CodingChallenge challenge){

        return repository.save(challenge);

    }

    public CodingChallenge update(Long id,CodingChallenge challenge){

        CodingChallenge c = findById(id);

        c.setTitre(challenge.getTitre());

        c.setDescription(challenge.getDescription());

        c.setNiveau(challenge.getNiveau());

        c.setDuree(challenge.getDuree());

        c.setScore(challenge.getScore());

        return repository.save(c);

    }

    public void delete(Long id){

        repository.deleteById(id);

    }

}