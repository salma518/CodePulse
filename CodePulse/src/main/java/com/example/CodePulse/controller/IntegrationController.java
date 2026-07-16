package com.example.CodePulse.controller;

import com.example.CodePulse.dto.ChallengeCompletedRequest;
import com.example.CodePulse.service.IntegrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/integration")
@RequiredArgsConstructor
public class IntegrationController {

    private final IntegrationService integrationService;

    @PostMapping("/challenge-completed")
    public ResponseEntity<String> receiveChallenges(
            @RequestBody List<ChallengeCompletedRequest> requests) {

       requests.forEach(integrationService::processChallenge);

        return ResponseEntity.ok("Intégration réalisée");

    }

}