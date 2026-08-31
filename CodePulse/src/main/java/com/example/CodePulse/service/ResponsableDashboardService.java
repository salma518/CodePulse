package com.example.CodePulse.service;

import com.example.CodePulse.dto.ResponsableDashboardDto;
import com.example.CodePulse.enums.Role;
import com.example.CodePulse.repository.CodingChallengeRepository;
import com.example.CodePulse.repository.FeedbackRepository;
import com.example.CodePulse.repository.QuestionFeedbackRepository;
import com.example.CodePulse.repository.QuestionHistoryRepository;
import com.example.CodePulse.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ResponsableDashboardService {

    private final UtilisateurRepository utilisateurRepository;
    private final FeedbackRepository feedbackRepository;
    private final CodingChallengeRepository codingChallengeRepository;
    private final QuestionFeedbackRepository questionFeedbackRepository;
    private final QuestionHistoryRepository questionHistoryRepository;

    public ResponsableDashboardDto getDashboard() {

        long totalUtilisateurs =
                utilisateurRepository.count();

        long totalCandidats =
                utilisateurRepository.countByRole(Role.CANDIDAT);

        long totalManagers =
                utilisateurRepository.countByRole(Role.MANAGER_RH);

        long totalAdminFeedback =
                utilisateurRepository.countByRole(Role.ADMIN_FEEDBACK);

        long totalAdminChallenge =
                utilisateurRepository.countByRole(Role.ADMIN_CHALLENGE);

        long totalFeedbacks =
                feedbackRepository.count();

        long totalChallenges =
                codingChallengeRepository.count();

        long totalQuestions =
                questionFeedbackRepository.countByArchivedFalse();

        long totalQuestionsArchivees =
                questionFeedbackRepository.countByArchivedTrue();

        long totalHistoriqueQuestions =
                questionHistoryRepository.count();

        return ResponsableDashboardDto.builder()

                .totalUtilisateurs(totalUtilisateurs)

                .totalCandidats(totalCandidats)

                .totalManagers(totalManagers)

                .totalAdminFeedback(totalAdminFeedback)

                .totalAdminChallenge(totalAdminChallenge)

                .totalFeedbacks(totalFeedbacks)

                .totalChallenges(totalChallenges)

                .totalQuestions(totalQuestions)

                .totalQuestionsArchivees(totalQuestionsArchivees)

                .totalHistoriqueQuestions(totalHistoriqueQuestions)

                .build();
    }
}