package com.example.CodePulse.controller;

import com.example.CodePulse.dto.ChallengeCompletedRequest;
import com.example.CodePulse.service.IntegrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/integration")
@RequiredArgsConstructor
public class IntegrationController {

    private final IntegrationService integrationService;

    @PostMapping("/challenge-completed")
    public ResponseEntity<String> receiveChallenge(
            @RequestBody ChallengeCompletedRequest request){

        integrationService.processChallenge(request);

        return ResponseEntity.ok("Challenge reçu avec succès");

    }

}