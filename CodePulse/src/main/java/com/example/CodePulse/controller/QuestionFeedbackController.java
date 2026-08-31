package com.example.CodePulse.controller;

import com.example.CodePulse.dto.QuestionFeedbackDto;
import com.example.CodePulse.dto.QuestionReponseAdminDto;
import com.example.CodePulse.entity.QuestionFeedback;
import com.example.CodePulse.service.QuestionFeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//
//@RestController
//@RequestMapping("/api/questions")
//@RequiredArgsConstructor
//public class QuestionFeedbackController {
//
//    private final QuestionFeedbackService service;
//
//    @PreAuthorize("hasRole('ADMIN_FEEDBACK')")
//    @PostMapping
//    public QuestionFeedbackDto create(@RequestBody QuestionFeedbackDto dto) {
//
//        return service.create(dto);
//
//    }
//
//    /**
//     * Liste de toutes les questions
//     * Accessible uniquement à ADMIN_FEEDBACK
//     */
//    @PreAuthorize("hasRole('ADMIN_FEEDBACK')")
//    @GetMapping
//    public List<QuestionFeedbackDto> getAll() {
//
//        return service.findAll();
//
//    }
//
//    @PreAuthorize("hasRole('ADMIN_FEEDBACK')")
//    @GetMapping("/{id}")
//    public QuestionFeedbackDto getById(@PathVariable Long id) {
//        return service.findById(id);
//    }
//
////    @PreAuthorize("hasRole('ADMIN_FEEDBACK')")
////    @PutMapping("/{id}")
////    public QuestionFeedbackDto update(
////            @PathVariable Long id,
////            @RequestBody QuestionFeedbackDto dto) {
////
////        return service.update(id, dto);
////
////    }
//
//    @PreAuthorize("hasRole('ADMIN_FEEDBACK')")
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Long id) {
//
//        service.delete(id);
//
//    }
//
////    @PreAuthorize("hasAnyRole('CANDIDAT','COLLABORATEUR')")
////    @GetMapping("/random")
////    public List<QuestionFeedbackDto> getRandomQuestions() {
////
////        return service.getRandomQuestions();
////
////    }
//
//    @PreAuthorize("hasAnyRole('CANDIDAT','COLLABORATEUR')")
//    @GetMapping("/random")
//    public List<QuestionFeedbackDto> getRandomQuestions(){
//
//        return service.getRandomQuestions();
//
//    }
//
//    @GetMapping
//    public Page<QuestionFeedback> getQuestions(
//
//            @RequestParam(defaultValue = "0")
//            int page,
//
//            @RequestParam(defaultValue = "10")
//            int size,
//
//            @RequestParam(defaultValue = "")
//            String search,
//
//            @RequestParam(required = false)
//            Boolean archived){
//
//        return service.getQuestions(
//                page,
//                size,
//                search,
//                archived
//        );
//
//    }
//
//    @PostMapping
//    public QuestionFeedback add(
//            @RequestBody QuestionFeedbackDto dto){
//
//        return service.add(dto);
//
//    }
//
//    @PutMapping("/{id}")
//    public QuestionFeedback update(
//
//            @PathVariable Long id,
//
//            @RequestBody QuestionFeedbackDto dto){
//
//        return service.update(id,dto);
//
//    }
//
//    @PutMapping("/{id}/archive")
//    public void archive(@PathVariable Long id){
//
//        service.archive(id);
//
//    }
//
//    @PutMapping("/{id}/restore")
//    public void restore(@PathVariable Long id){
//
//        service.restore(id);
//
//    }
//
//}

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
public class QuestionFeedbackController {

    private final QuestionFeedbackService service;

    // candidat
    @PreAuthorize("hasAnyRole('CANDIDAT','COLLABORATEUR')")
    @GetMapping("/random")
    public List<QuestionFeedbackDto> getRandomQuestions(){
        return service.getRandomQuestions();
    }

    // admin feedback
    @PreAuthorize("hasRole('ADMIN_FEEDBACK')")
    @GetMapping
    public Page<QuestionFeedbackDto> getQuestions(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(defaultValue = "")
            String search,

            @RequestParam(required = false)
            Boolean archived){

        return service.getQuestions(page-1,size,search,archived);
    }

    @PreAuthorize("hasRole('ADMIN_FEEDBACK')")
    @GetMapping("/{id}")
    public QuestionFeedbackDto getById(
            @PathVariable Long id){

        return service.findById(id);

    }

    @PreAuthorize("hasRole('ADMIN_FEEDBACK')")
    @PostMapping
    public QuestionFeedback add(
            @RequestBody QuestionFeedbackDto dto){

        return service.add(dto);

    }

    @PreAuthorize("hasRole('ADMIN_FEEDBACK')")
    @PutMapping("/{id}")
    public QuestionFeedback update(
            @PathVariable Long id,
            @RequestBody QuestionFeedbackDto dto){

        return service.update(id,dto);

    }

    @PreAuthorize("hasRole('ADMIN_FEEDBACK')")
    @PutMapping("/{id}/archive")
    public void archive(@PathVariable Long id){

        service.archive(id);

    }

    @PreAuthorize("hasRole('ADMIN_FEEDBACK')")
    @PutMapping("/{id}/restore")
    public void restore(@PathVariable Long id){

        service.restore(id);

    }

    @PreAuthorize("hasRole('ADMIN_FEEDBACK')")
    @DeleteMapping("/{id}")
    public void deleteD(@PathVariable Long id){

        service.deleteD(id);

    }

    @GetMapping("/{id}/reponses")
    public ResponseEntity<List<QuestionReponseAdminDto>> getReponses(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                service.getReponsesByQuestion(id)
        );

    }
}