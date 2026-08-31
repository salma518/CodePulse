package com.example.CodePulse.controller;

import com.example.CodePulse.dto.*;
import com.example.CodePulse.enums.StatutFeedback;
import com.example.CodePulse.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/feedback")
@RequiredArgsConstructor
public class FeedbackController {

    private final FeedbackService service;

    @PostMapping
    public FeedbackDto create(@RequestBody FeedbackDto dto) {
        try {
            return service.create(dto);
        } catch (Exception e){
            e.printStackTrace();
            throw e;
        }

    }

    @GetMapping("/access/{challengeId}")
    public FeedbackAccessDto checkAccess(
            @PathVariable Long challengeId){

        return service.checkAccess(challengeId);

    }

    @GetMapping
    public List<FeedbackDto> getAll() {

        return service.findAll();

    }

    @GetMapping("/{id}")
    public FeedbackDto getById(@PathVariable Long id) {

        return service.findById(id);

    }

    // Feedback d'un challenge
    @GetMapping("/challenge/{id}")
    public List<FeedbackDto> getByChallenge(@PathVariable Long id) {

        return service.findByChallenge(id);

    }


//    // Feedback d'un utilisateur
//    @GetMapping("/utilisateur/{id}")
//    public List<FeedbackDto> getByUtilisateur(@PathVariable Long id) {
//        return service.findByUtilisateur(id);
//
//    }


    // Suppression
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {

        service.delete(id);

    }

    @GetMapping("/{id}/detail")
    public FeedbackDto getDetail(@PathVariable Long id){
        return service.findDetail(id);
    }

    @GetMapping("/dashboard")
    public FeedbackDashboardDto dashboard(){
        return service.getDashboard();
    }

    @PostMapping("/draft")
    public FeedbackDto saveDraft(@RequestBody FeedbackDto dto){

        return service.saveDraft(dto);

    }

    @PostMapping("/submit")
    public FeedbackDto submit(@RequestBody FeedbackDto dto){

        return service.submit(dto);

    }

    @GetMapping("/statut/{statut}")
    public List<FeedbackDto> getByStatut(
            @PathVariable StatutFeedback statut){

        return service.findByStatut(statut);

    }

    @GetMapping("/search")
    public List<FeedbackDto> search(
            @RequestParam String nom){

        return service.searchByNom(nom);

    }

//    @GetMapping("/manager")
//    public List<FeedbackDto> getManagerFeedbacks(){
//
//        return service.findAll();
//    }

//    @GetMapping("/manager")
//    public List<FeedbackDto> managerFeedbacks(
//
//            @RequestParam(required = false) String search,
//
//            @RequestParam(required = false) StatutFeedback statut){
//
//        return service.managerFeedbacks(search, statut);
//
//    }

    @GetMapping("/manager")
    public Page<FeedbackDto> managerFeedbacks(

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,

            @RequestParam(required = false) String search,

            @RequestParam(required = false) StatutFeedback statut

    ){

        return service.managerFeedbacks(
                page - 1,
                size,
                search,
                statut
        );

    }
    @GetMapping("/candidat/{id}")
    public List<FeedbackDto> getByCandidat(@PathVariable Long id){
        return service.findByUtilisateur(id);
    }
//
//    @GetMapping("/me")
//    public List<FeedbackDto> getMyFeedbacks(){
//
//        return service.getMyFeedbacks();
//
//    }

    @GetMapping("/me")
    public Page<FeedbackDto> getMyFeedbacks(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "5")
            int size,

            @RequestParam(required = false)
            StatutFeedback statut,

            @RequestParam(defaultValue = "")
            String search

    ) {

        return service.getMyFeedbacks(
                page -1,
                size,
                statut,
                search
        );

    }
//
    @PreAuthorize("hasRole('ADMIN_FEEDBACK')")
    @GetMapping("/admin")
    public Page<FeedbackAdminDto> getAllFeedbacks(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(required = false)
            String search,

            @RequestParam(required = false)
            StatutFeedback statut
    ){

        return service.getAllFeedbacks(
                page -1,
                size,
                search,
                statut
        );

    }

    @PreAuthorize("hasRole('ADMIN_FEEDBACK')")
    @GetMapping("/admin/challenges-reminder")
    public List<ChallengeReminderDto> getChallengesForReminder() {

        return service.getChallengesForReminder();

    }

    @PreAuthorize("hasRole('ADMIN_FEEDBACK')")
    @PostMapping("/admin/send-reminders")
    public Map<String, Object> sendManualReminders(
            @RequestBody List<ManualReminderRequest> challenges) {

        return service.sendManualReminders(challenges);

    }

 @PreAuthorize("hasRole('ADMIN_FEEDBACK')")
    @GetMapping("/admin/{id}")
    public FeedbackDetailDto getFeedback(

            @PathVariable Long id

    ){

        return service.getFeedback(id);

    }

    @GetMapping("/utilisateur/{id}")
    public Page<FeedbackDto> getByUtilisateur(

            @PathVariable Long id,

            @RequestParam(defaultValue="0")
            int page,

            @RequestParam(defaultValue="5")
            int size,

            @RequestParam(defaultValue="")
            String search

    ){

        return service.getByUtilisateur(

                id,

                page -1,

                size,

                search

        );

    }

}