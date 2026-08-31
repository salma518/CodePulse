package com.example.CodePulse.controller;

import com.example.CodePulse.dto.ResponsableDashboardDto;
import com.example.CodePulse.service.ResponsableDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/responsable/dashboard")
@RequiredArgsConstructor
public class ResponsableDashboardController {

    private final ResponsableDashboardService responsableDashboardService;

    @GetMapping
    @PreAuthorize("hasRole('RESPONSABLE')")
    public ResponseEntity<ResponsableDashboardDto> getDashboard() {

        return ResponseEntity.ok(
                responsableDashboardService.getDashboard()
        );
    }
}