package com.example.CodePulse.service;

import com.example.CodePulse.dto.DashboardDto;
import com.example.CodePulse.dto.FeedbackDto;
import com.example.CodePulse.entity.Feedback;
import com.example.CodePulse.enums.Role;
import com.example.CodePulse.enums.StatutFeedback;
import com.example.CodePulse.repository.CodingChallengeRepository;
import com.example.CodePulse.repository.FeedbackRepository;
import com.example.CodePulse.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final UtilisateurRepository utilisateurRepository;
    private final CodingChallengeRepository challengeRepository;
    private final FeedbackRepository feedbackRepository;

    public DashboardDto getDashboard() {

        DashboardDto dto = new DashboardDto();

        dto.setTotalCandidats(
                utilisateurRepository.countByRole(Role.CANDIDAT));

        dto.setTotalChallenges(
                challengeRepository.count());

        dto.setTotalFeedbacks(
                feedbackRepository.count());

        Double moyenneFeedback = feedbackRepository.averageNote();

        dto.setMoyenneFeedback(
                moyenneFeedback == null ? 0 : moyenneFeedback);

        Double moyenneScore = challengeRepository.averageScore();

        dto.setMoyenneScore(
                moyenneScore == null ? 0 : moyenneScore);

        dto.setChallengesTermines(
                feedbackRepository.countByStatut(
                        StatutFeedback.SOUMIS));

        dto.setChallengesEnCours(
                feedbackRepository.countByStatut(
                        StatutFeedback.EN_COURS));

        dto.setChallengesNonSoumis(
                feedbackRepository.countByStatut(
                        StatutFeedback.NON_SOUMIS));

        dto.setLatestFeedbacks(
                feedbackRepository.findTop5ByOrderByCreatedAtDesc()
                        .stream()
                        .map(this::toDto)
                        .toList());

//        dto.setFeedbackLabels(
//                List.of(
//                        "14/07",
//                        "20/07",
//                        "22/07"
//                )
//        );
//
//        dto.setFeedbackValues(
//                List.of(
//                        1L,
//                        2L,
//                        2L
//                )
//        );

        List<Object[]> evolution = feedbackRepository.getFeedbackEvolution();

        dto.setFeedbackLabels(
                evolution.stream()
                        .map(e -> e[0].toString())
                        .toList());

        dto.setFeedbackValues(
                evolution.stream()
                        .map(e -> ((Number) e[1]).longValue())
                        .toList());
        return dto;
    }

    private FeedbackDto toDto(Feedback feedback) {

        FeedbackDto dto = new FeedbackDto();

        dto.setId(feedback.getId());
        dto.setCandidat(
                feedback.getUtilisateur().getNom()
                        + " "
                        + feedback.getUtilisateur().getPrenom());

        dto.setChallenge(
                feedback.getChallenge().getTitre());

        dto.setNoteGlobale(
                feedback.getNoteGlobale());

        dto.setCreatedAt(
                feedback.getCreatedAt());

        dto.setStatut(feedback.getStatut());

        return dto;
    }

}