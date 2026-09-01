package com.example.CodePulse.controller;

import com.example.CodePulse.dto.QuestionHistoryDto;
import com.example.CodePulse.enums.QuestionAction;
import com.example.CodePulse.service.QuestionHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/responsable/question-history")
@RequiredArgsConstructor
public class QuestionHistoryController {

    private final QuestionHistoryService questionHistoryService;

    /**
     * Historique complet
     */
    @GetMapping
    @PreAuthorize("hasRole('RESPONSABLE')")
    public ResponseEntity<Page<QuestionHistoryDto>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search
    ) {

        if (search != null && !search.trim().isEmpty()) {

            return ResponseEntity.ok(
                    questionHistoryService.search(
                            search,
                            page - 1,
                            size
                    )
            );
        }

        return ResponseEntity.ok(
                questionHistoryService.findAll(
                        page - 1,
                        size
                )
        );
    }


    /**
     * Historique filtré par action
     */
    @GetMapping("/action")
    @PreAuthorize("hasRole('RESPONSABLE')")
    public ResponseEntity<Page<QuestionHistoryDto>> findByAction(
            @RequestParam QuestionAction action,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search
    ) {

        if (search != null && !search.trim().isEmpty()) {

            return ResponseEntity.ok(
                    questionHistoryService.searchByAction(
                            search,
                            action,
                            page - 1,
                            size
                    )
            );
        }

        return ResponseEntity.ok(
                questionHistoryService.findByAction(
                        action,
                        page - 1,
                        size
                )
        );
    }
}