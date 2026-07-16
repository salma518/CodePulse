package com.example.CodePulse.controller;

import com.example.CodePulse.dto.CodingChallengeDto;
import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.service.CodingChallengeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/challenges")
@RequiredArgsConstructor
public class CodingChallengeController {

    private final CodingChallengeService service;

    @GetMapping
    public List<CodingChallengeDto> getAll(){
        return service.findAll();

    }

    @GetMapping("/{id}")
    public CodingChallengeDto getById(@PathVariable Long id){
//        return service.findById(id);
        return service.findById(id);

    }

    @PostMapping
    public CodingChallenge create(@RequestBody CodingChallenge challenge){
        return service.save(challenge);

    }

    @PutMapping("/{id}")
    public CodingChallenge update(@PathVariable Long id, @RequestBody CodingChallenge challenge){
        return service.update(id,challenge);

    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);

    }

}