package com.example.CodePulse.controller;

import com.example.CodePulse.dto.FeedbackAccessDto;
import com.example.CodePulse.dto.FeedbackDto;
import com.example.CodePulse.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feedback")
@RequiredArgsConstructor
public class FeedbackController {

    private final FeedbackService service;

    // Créer un feedback
    @PostMapping
    public FeedbackDto create(@RequestBody FeedbackDto dto) {
        return service.create(dto);
    }

    @GetMapping("/access/{challengeId}")
    public FeedbackAccessDto checkAccess(
            @PathVariable Long challengeId){

        return service.checkAccess(challengeId);

    }

    // Tous les feedbacks
    @GetMapping
    public List<FeedbackDto> getAll() {

        return service.findAll();

    }

    // Feedback par ID
    @GetMapping("/{id}")
    public FeedbackDto getById(@PathVariable Long id) {

        return service.findById(id);

    }

    // Feedback d'un challenge
    @GetMapping("/challenge/{id}")
    public List<FeedbackDto> getByChallenge(@PathVariable Long id) {

        return service.findByChallenge(id);

    }


    // Feedback d'un utilisateur
    @GetMapping("/utilisateur/{id}")
    public List<FeedbackDto> getByUtilisateur(@PathVariable Long id) {

        return service.findByUtilisateur(id);

    }


    // Suppression
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {

        service.delete(id);

    }

}