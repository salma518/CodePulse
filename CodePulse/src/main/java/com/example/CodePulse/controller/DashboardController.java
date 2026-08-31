package com.example.CodePulse.controller;

import com.example.CodePulse.dto.DashboardDto;
import com.example.CodePulse.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard-rh")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping
    @PreAuthorize("hasAnyRole('MANAGER_RH','ADMIN_FEEDBACK')")
    public DashboardDto getDashboard(){

        return dashboardService.getDashboard();

    }

}