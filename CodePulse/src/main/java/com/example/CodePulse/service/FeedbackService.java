package com.example.CodePulse.service;

import com.example.CodePulse.dto.*;
import com.example.CodePulse.entity.*;
import com.example.CodePulse.enums.Role;
import com.example.CodePulse.enums.StatutFeedback;
import com.example.CodePulse.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final CodingChallengeRepository challengeRepository;
    private final QuestionFeedbackRepository questionRepository;
    private final EmailService emailService;


    @Transactional
    public FeedbackDto create(FeedbackDto dto) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        Utilisateur utilisateur = utilisateurRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Utilisateur introuvable"));

        if (utilisateur.getRole() != Role.CANDIDAT && utilisateur.getRole() != Role.COLLABORATEUR) {

            throw new RuntimeException(
                    "Seuls les candidats et collaborateurs peuvent envoyer un feedback");
        }

        CodingChallenge challenge = challengeRepository
                .findByChallengeId(dto.getChallengeId())
                .orElseThrow(() ->
                        new RuntimeException("Challenge introuvable"));

        if (challenge.getUtilisateur() == null
                || !challenge.getUtilisateur().getId().equals(utilisateur.getId())) {

            throw new RuntimeException(
                    "Vous ne pouvez pas répondre à ce challenge");
        }

        Optional<Feedback> feedbackOptional =
                feedbackRepository.findByUtilisateurIdAndChallengeId(
                        utilisateur.getId(),
                        challenge.getId());

        Feedback feedback;

        if (feedbackOptional.isPresent()) {

            feedback = feedbackOptional.get();

            if (feedback.getStatut() == StatutFeedback.SOUMIS) {

                throw new RuntimeException(
                        "Ce feedback a déjà été soumis.");

            }

        } else {

            feedback = new Feedback();

            feedback.setUtilisateur(utilisateur);
            feedback.setChallenge(challenge);
            feedback.setCreatedAt(LocalDateTime.now());
            feedback.setStatut(StatutFeedback.NON_SOUMIS);

        }

        feedback.setCommentaire(dto.getCommentaire());
        feedback.setNoteGlobale(dto.getNoteGlobale());
        feedback.setStatut(dto.getStatut());

        feedback.getReponses().clear();

        feedback = feedbackRepository.save(feedback);

        if (dto.getReponses() != null) {

            for (ReponseFeedbackDto dtoReponse : dto.getReponses()) {

                QuestionFeedback question = questionRepository
                        .findById(dtoReponse.getQuestionId())
                        .orElseThrow(() ->
                                new RuntimeException("Question introuvable"));

                ReponseFeedback reponse = new ReponseFeedback();

                reponse.setFeedback(feedback);
                reponse.setQuestion(question);
                reponse.setQuestionTexte(question.getLibelle());
                reponse.setValeur(dtoReponse.getValeur());

                feedback.getReponses().add(reponse);
            }
        }

        feedback = feedbackRepository.save(feedback);

        return toDto(feedback);
    }

    @Transactional
    public FeedbackDto saveDraft(FeedbackDto dto){
        dto.setStatut(StatutFeedback.EN_COURS);
        return create(dto);
    }

    @Transactional
    public FeedbackDto submit(FeedbackDto dto){
        dto.setStatut(StatutFeedback.SOUMIS);
        return create(dto);
    }

    public List<FeedbackDto> findAll() {

        return feedbackRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();

    }

    public FeedbackDto findById(Long id) {

        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Feedback introuvable"));

        return toDto(feedback);

    }

    public List<FeedbackDto> findByChallenge(Long challengeId) {

        return feedbackRepository.findByChallengeId(challengeId)
                .stream()
                .map(this::toDto)
                .toList();

    }

    public List<FeedbackDto> findByUtilisateur(Long utilisateurId) {

        return feedbackRepository.findByUtilisateurId(utilisateurId)
                .stream()
                .map(this::toDto)
                .toList();

    }

    public void delete(Long id) {

        feedbackRepository.deleteById(id);

    }

    private FeedbackDto toDto(Feedback feedback) {

        FeedbackDto dto = new FeedbackDto();

        dto.setId(feedback.getId());
        dto.setNoteGlobale(feedback.getNoteGlobale());
        dto.setCommentaire(feedback.getCommentaire());
        dto.setCreatedAt(feedback.getCreatedAt());
        dto.setStatut(feedback.getStatut());
        dto.setEmail(feedback.getUtilisateur().getEmail());
        dto.setChallengeId(feedback.getChallenge().getChallengeId());
        dto.setChallenge(feedback.getChallenge().getTitre());
        dto.setCandidat(
                feedback.getUtilisateur().getNom() + " " + feedback.getUtilisateur().getPrenom());

        if (feedback.getReponses() != null) {
            dto.setReponses(
                    feedback.getReponses()
                            .stream()
                            .map(this::toReponseDto)
                            .toList()
            );
        }

        return dto;

    }

    public FeedbackAccessDto checkAccess(Long challengeId) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        System.out.println("Create Feedback");
        System.out.println("Authentication=" + authentication);

        String email = authentication.getName();

        Utilisateur utilisateur = utilisateurRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Utilisateur introuvable"));

        System.out.println("Utilisateur = " + utilisateur.getEmail());
        System.out.println("Role = " + utilisateur.getRole());

        CodingChallenge challenge = challengeRepository
                .findByChallengeId(challengeId)
                .orElseThrow(() ->
                        new RuntimeException("Challenge introuvable"));

        System.out.println("Challenge Pk id = " + challenge.getId());
        System.out.println("Challenge metier id = " + challenge.getChallengeId());
        System.out.println("Owner id = " + challenge.getUtilisateur().getId());
        System.out.println("Connected user id =" + utilisateur.getId());

        FeedbackAccessDto dto = new FeedbackAccessDto();

        if (challenge.getUtilisateur() == null
                || !challenge.getUtilisateur().getId().equals(utilisateur.getId())) {

            dto.setAuthorized(false);
            dto.setAlreadySubmitted(false);

            return dto;

        }

        dto.setAuthorized(true);

        Optional<Feedback> feedback =
                feedbackRepository.findByUtilisateurIdAndChallengeId(
                        utilisateur.getId(),
                        challenge.getId());
        boolean dejaRepondu =
                feedback.isPresent()
                && feedback.get().getStatut() == StatutFeedback.SOUMIS;
        dto.setAlreadySubmitted(dejaRepondu);

        return dto;

    }

    public FeedbackDto findDetail(Long id){
        Feedback feedback = feedbackRepository.findWithDetailsById(id)
                .orElseThrow(() ->
                        new RuntimeException("Feedback introuvable"));
        return toDto(feedback);
    }

    private ReponseFeedbackDto toReponseDto(ReponseFeedback reponse){

        ReponseFeedbackDto dto = new ReponseFeedbackDto();

        dto.setQuestionId(
                reponse.getQuestion().getId());

        dto.setQuestion(
                reponse.getQuestionTexte());

        dto.setType(
                reponse.getQuestion().getType().name());

        dto.setValeur(
                reponse.getValeur());

        return dto;

    }

    public FeedbackDashboardDto getDashboard(){

        FeedbackDashboardDto dto = new FeedbackDashboardDto();


        dto.setTotalFeedbacks(
                feedbackRepository.count()
        );

        Double moyenne =
                feedbackRepository.averageNote();

        dto.setMoyenneNotes(
                moyenne == null ? 0 : moyenne
        );

        dto.setFeedbacksSemaine(

                feedbackRepository.countByCreatedAtAfter(

                        LocalDateTime.now().minusDays(7)

                )

        );


        long totalChallenges =
                challengeRepository.count();

        if(totalChallenges == 0){

            dto.setTauxReponse(0.0);

        }else{

            dto.setTauxReponse(

                    (feedbackRepository.count()*100.0)

                            / totalChallenges

            );

        }

        dto.setNbSoumis(
                feedbackRepository.countByStatut(StatutFeedback.SOUMIS)
        );

        dto.setNbBrouillons(
                feedbackRepository.countByStatut(StatutFeedback.EN_COURS)
        );

        dto.setNbNonSoumis(
                feedbackRepository.countByStatut(StatutFeedback.NON_SOUMIS)
        );

        List<Object[]> evolution =
                feedbackRepository.getFeedbackEvolution();

        dto.setEvolutionLabels(

                evolution.stream()

                        .map(r -> r[0].toString())

                        .toList()

        );

        dto.setEvolutionValues(

                evolution.stream()

                        .map(r -> ((Number) r[1]).longValue())

                        .toList()

        );

        dto.setDerniersFeedbacks(

                feedbackRepository

                        .findTop5ByOrderByCreatedAtDesc()

                        .stream()

                        .map(this::toDto)

                        .toList()

        );

        return dto;

    }

    public List<FeedbackDto> findByStatut(StatutFeedback statut){

        return feedbackRepository
                .findByStatut(statut)
                .stream()
                .map(this::toDto)
                .toList();

    }

    public List<FeedbackDto> searchByNom(String nom){

        return feedbackRepository
                .findByUtilisateurNomContainingIgnoreCase(nom)
                .stream()
                .map(this::toDto)
                .toList();

    }

    public Page<FeedbackDto> getMyFeedbacks(
            int page,
            int size,
            StatutFeedback statut,
            String search
    ) {

        Pageable pageable =
                PageRequest.of(page, size, Sort.by("createdAt").descending());

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Utilisateur utilisateur =
                utilisateurRepository.findByEmail(email)
                        .orElseThrow();

        if (search == null) {
            search = "";
        }

        Page<Feedback> feedbacks;

        if (!search.isBlank()) {

            feedbacks = feedbackRepository.searchByUtilisateur(
                    utilisateur.getId(),
                    search,
                    pageable
            );

        } else if (statut == null) {

            feedbacks = feedbackRepository.findByUtilisateurId(
                    utilisateur.getId(),
                    pageable
            );

        } else {

            feedbacks = feedbackRepository.findByUtilisateurIdAndStatut(
                    utilisateur.getId(),
                    statut,
                    pageable
            );

        }

        return feedbacks.map(this::toDto);
    }

//    public List<FeedbackDto> getMyFeedbacks(){
//
//        Authentication authentication =
//                SecurityContextHolder.getContext().getAuthentication();
//
//        String email =
//                authentication.getName();
//
//        Utilisateur utilisateur =
//                utilisateurRepository.findByEmail(email)
//                        .orElseThrow(() ->
//                                new RuntimeException("Utilisateur introuvable"));
//
//        return feedbackRepository
//                .findByUtilisateurId(utilisateur.getId())
//                .stream()
//                .map(this::toDto)
//                .toList();
//
//    }

//    public List<FeedbackDto> managerFeedbacks(String search, StatutFeedback statut){
//
//        return feedbackRepository
//                .search(search, statut)
//                .stream()
//                .map(this::toDto)
//                .toList();
//
//    }

    public Page<FeedbackDto> managerFeedbacks(
            int page,
            int size,
            String search,
            StatutFeedback statut
    ){

        if(search == null){
            search="";
        }

        Pageable pageable =
                PageRequest.of(page,size,
                        Sort.by("createdAt").descending());

        return feedbackRepository

                .search(search,statut,pageable)

                .map(this::toDto);

    }

    public Page<FeedbackAdminDto> getAllFeedbacks(
            int page,
            int size,
            String search,
            StatutFeedback statut

    ){

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdAt").descending()
        );

        if(search == null){
            search = "";
        }


        Page<Feedback> feedbacks = feedbackRepository.search(
                search,
                statut,
                PageRequest.of(page, size)
        );

        return feedbacks.map(this::mapAdminDto);

    }

    private FeedbackAdminDto mapAdminDto(Feedback feedback){

        return FeedbackAdminDto.builder()

                .id(feedback.getId())

                .candidat(
                        feedback.getUtilisateur().getPrenom()
                                + " "
                                + feedback.getUtilisateur().getNom()
                )

                .challengeId(
                        feedback.getChallenge().getChallengeId()
                )

                .email(
                        feedback.getUtilisateur().getEmail()
                )

                .createdAt(
                        feedback.getCreatedAt()
                )

                .statut(
                        feedback.getStatut()
                )

                .noteGlobale(
                        feedback.getNoteGlobale()
                )

                .nombreQuestions(
                        feedback.getReponses().size()
                )

                .challenge(
                        feedback.getChallenge().getTitre()
                )

                .nombreReponses(
                        (int) feedback.getReponses()
                                .stream()
                                .filter(r ->

                                        r.getValeur()!=null &&
                                                !r.getValeur().isBlank()

                                )
                                .count()
                )

                .build();

    }

    public FeedbackDetailDto getFeedback(Long id){

        Feedback feedback = feedbackRepository
                .findWithReponsesById(id)
                .orElseThrow(() ->

                        new RuntimeException("Feedback introuvable")

                );

        List<FeedbackAnswerDto> reponses =

                feedback.getReponses()

                        .stream()

                        .map(this::mapAnswer)

                        .toList();

        return FeedbackDetailDto.builder()

                .id(feedback.getId())

                .candidat(
                        feedback.getUtilisateur().getPrenom()
                                + " "
                                + feedback.getUtilisateur().getNom()
                )

                .email(
                        feedback.getUtilisateur().getEmail()
                )

                .createdAt(
                        feedback.getCreatedAt()
                )

                .noteGlobale(
                        feedback.getNoteGlobale()
                )

                .statut(
                        feedback.getStatut()
                )

                .reponses(
                        reponses
                )
                .challenge(
                        feedback.getChallenge().getTitre()
                )

                .build();

    }

    private FeedbackAnswerDto mapAnswer(
            ReponseFeedback reponse
    ){

        return FeedbackAnswerDto.builder()

                .questionId(
                        reponse.getQuestion().getId()
                )

                .question(
                        reponse.getQuestionTexte()
                )

                .type(
                        reponse.getQuestion()
                                .getType()
                                .name()
                )

                .valeur(
                        reponse.getValeur()
                )

                .build();

    }

    public Page<FeedbackDto> getByUtilisateur(
            Long utilisateurId,
            int page,
            int size,
            String search
    ){

        if(search == null){

            search = "";

        }

        Pageable pageable =
                PageRequest.of(page,size);

        return feedbackRepository

                .searchByUtilisateur(

                        utilisateurId,

                        search,

                        pageable

                )

                .map(this::toDto);

    }

    public List<ChallengeReminderDto> getChallengesForReminder() {

        List<CodingChallenge> challenges =
                feedbackRepository.findAllChallengesWithUtilisateur();

        return challenges.stream()
                .filter(challenge -> challenge.getUtilisateur() != null)
                .map(challenge -> {

                    Utilisateur utilisateur =
                            challenge.getUtilisateur();

                    Optional<Feedback> feedback =
                            feedbackRepository.findByUtilisateurAndChallenge(
                                    utilisateur,
                                    challenge
                            );

                    String statut;

                    if (feedback.isPresent()) {

                        statut = feedback.get()
                                .getStatut()
                                .name();

                    } else {

                        statut = StatutFeedback.NON_SOUMIS.name();

                    }

                    return new ChallengeReminderDto(
                            challenge.getId(),
                            challenge.getTitre(),
                            statut,
                            utilisateur.getId(),
                            utilisateur.getPrenom(),
                            utilisateur.getNom(),
                            utilisateur.getEmail(),
                            challenge.getDateCompletion()
                    );

                })
                .toList();
    }

    @Transactional
    public Map<String, Object> sendManualReminders(
            List<ManualReminderRequest> challenges) {

        if (challenges == null || challenges.isEmpty()) {

            return Map.of(
                    "sent", 0,
                    "skipped", 0,
                    "message", "Aucun challenge sélectionné."
            );
        }

        int sent = 0;
        int skipped = 0;

        for (ManualReminderRequest request : challenges) {

            if (request == null || request.getChallengeId() == null) {
                skipped++;
                continue;
            }

            Long challengeId = request.getChallengeId();

            Optional<CodingChallenge> optionalChallenge =
                    challengeRepository.findById(challengeId);

            if (optionalChallenge.isEmpty()) {
                skipped++;
                continue;
            }

            CodingChallenge challenge =
                    optionalChallenge.get();

            Optional<Feedback> optionalFeedback =
                    feedbackRepository.findByChallengeId(
                                    challenge.getId()
                            )
                            .stream()
                            .filter(feedback ->
                                    feedback.getStatut() == StatutFeedback.EN_COURS
                                            || feedback.getStatut() == StatutFeedback.NON_SOUMIS
                            )
                            .findFirst();

            if (optionalFeedback.isEmpty()) {
                skipped++;
                continue;
            }

            Feedback feedback =
                    optionalFeedback.get();

            Utilisateur utilisateur =
                    feedback.getUtilisateur();

            if (utilisateur == null) {
                skipped++;
                continue;
            }

            if (utilisateur.getEmail() == null
                    || utilisateur.getEmail().isBlank()) {

                skipped++;
                continue;
            }

            emailService.sendManualReminderEmail(
                    utilisateur,
                    challenge
            );

            sent++;
        }

        return Map.of(
                "sent", sent,
                "skipped", skipped,
                "message", sent + " email(s) envoyé(s)."
        );
    }

//    @Transactional
//    public Map<String, Object> sendManualReminders(
//            List<Long> challengeIds) {
//
//        if (challengeIds == null || challengeIds.isEmpty()) {
//
//            return Map.of(
//                    "sent", 0,
//                    "skipped", 0,
//                    "message", "Aucun challenge sélectionné."
//            );
//
//        }
//
//        int sent = 0;
//        int skipped = 0;
//
//        for (Long challengeId : challengeIds) {
//
//            Optional<CodingChallenge> optionalChallenge =
//                    challengeRepository.findByChallengeId(challengeId);
//
//            if (optionalChallenge.isEmpty()) {
//
//                skipped++;
//
//                continue;
//            }
//
//            CodingChallenge challenge =
//                    optionalChallenge.get();
//
//            Utilisateur utilisateur =
//                    challenge.getUtilisateur();
//
//            if (utilisateur == null) {
//
//                skipped++;
//
//                continue;
//            }
//
//            if (
//                    utilisateur.getEmail() == null
//                            || utilisateur.getEmail().isBlank()
//            ) {
//
//                skipped++;
//
//                continue;
//            }
//
//
//            Optional<Feedback> optionalFeedback =
//                    feedbackRepository.findByUtilisateurAndChallenge(
//                            utilisateur,
//                            challenge
//                    );
//
//
//            /*
//             * SOUMIS = jamais envoyé
//             */
//            if (
//                    optionalFeedback.isPresent()
//                            &&
//                            optionalFeedback.get().getStatut()
//                                    == StatutFeedback.SOUMIS
//            ) {
//
//                skipped++;
//
//                continue;
//            }
//
//
//            /*
//             * EN_COURS ou NON_SOUMIS
//             * => email autorisé
//             */
//            emailService.sendManualReminderEmail(
//                    utilisateur,
//                    challenge
//            );
//
//            sent++;
//
//        }
//
//
//        return Map.of(
//                "sent",
//                sent,
//
//                "skipped",
//                skipped,
//
//                "message",
//                sent + " email(s) envoyé(s)."
//        );
//
//    }
}

