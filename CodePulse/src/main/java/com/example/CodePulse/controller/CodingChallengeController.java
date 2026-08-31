package com.example.CodePulse.controller;

import com.example.CodePulse.dto.CodingChallengeDto;
import com.example.CodePulse.entity.CodingChallenge;
import com.example.CodePulse.service.CodingChallengeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/challenges")
@RequiredArgsConstructor
public class CodingChallengeController {

    private final CodingChallengeService service;

    @GetMapping
    public Page<CodingChallengeDto> getAll(

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "challengeId") String sortBy,
            @RequestParam(defaultValue = "asc") String direction

    ){

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page-1,size,sort);

        return service.findAll(pageable);

    }

    @GetMapping("/search")
    public Page<CodingChallengeDto> search(

            @RequestParam String keyword,

            @RequestParam(defaultValue="0") int page,

            @RequestParam(defaultValue="10") int size

    ){

        return service.search(keyword,PageRequest.of(page-1,size));

    }
    @GetMapping("/{id}")
    public CodingChallengeDto getById(@PathVariable Long id){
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

    @GetMapping("/me")
    public List<CodingChallengeDto> getMyChallenges(){
        return service.getMyChallenges();
    }

}