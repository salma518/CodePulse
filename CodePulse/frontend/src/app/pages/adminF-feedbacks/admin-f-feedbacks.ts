import {
  ChangeDetectorRef,
  Component,
  OnInit
} from '@angular/core';

import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { FeedbackService } from '../../services/feedback.service';

import { FeedbackAdmin } from '../../models/feedback-admin';
import { FeedbackDetail } from '../../models/feedback-detail';

import { PaginationComponent }
  from '../../components/pagination/pagination';

import { ChallengeReminder }
  from '../../models/challengeReminder';


@Component({
  selector: 'app-admin-f-feedbacks',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    PaginationComponent
  ],
  templateUrl: './admin-f-feedbacks.html',
  styleUrl: './admin-f-feedbacks.css'
})
export class AdminFFeedbacksComponent implements OnInit {

  feedbacks: FeedbackAdmin[] = [];

  challenges: ChallengeReminder[] = [];

  selectedFeedback?: FeedbackDetail;

  /**
   * IDs des challenges sélectionnés.
   */
  selectedChallengeIds = new Set<number>();

  page = 0;

  size = 10;

  totalPages = 0;

  totalElements = 0;

  search = '';

  statut: string | null = null;

  dateDebut: string | null = null;

  dateFin: string | null = null;

  showModal = false;

  private searchTimeout: any;


  constructor(
    private feedbackService: FeedbackService,
    private cdr: ChangeDetectorRef
  ) {
  }


  ngOnInit(): void {

    this.loadFeedbacks();

    this.loadChallenges();

  }


  /**
   * Charge le tableau des feedbacks.
   */
  loadFeedbacks(): void {

    this.feedbackService.getAdminFeedbacks(
      this.page,
      this.size,
      this.search,
      this.statut
    ).subscribe({

      next: page => {

        this.feedbacks = page.content;

        this.totalPages = page.totalPages;

        this.totalElements = page.totalElements;

        /**
         * On retire de la sélection les éléments qui
         * ne sont plus présents / plus éligibles.
         */
        this.cleanSelection();

        this.cdr.detectChanges();

      },

      error: err => {

        console.error(
          'Erreur chargement feedbacks',
          err
        );

      }

    });

  }


  /**
   * Charge les challenges via l'API.
   *
   * Cette API permet de connaître les challenges
   * NON_SOUMIS même lorsqu'il n'existe pas encore
   * de feedback en base.
   */
  loadChallenges(): void {

    this.feedbackService.getChallengesForReminder()
      .subscribe({

        next: challenges => {

          this.challenges = challenges;

          this.cleanSelection();

          this.cdr.detectChanges();

        },

        error: err => {

          console.error(
            'Erreur chargement challenges',
            err
          );

        }

      });

  }


  /**
   * Un challenge est éligible si son feedback
   * est EN_COURS ou NON_SOUMIS.
   *
   * SOUMIS n'est jamais sélectionnable.
   */
  isEligible(
    feedback: FeedbackAdmin
  ): boolean {

    return feedback.statut === 'EN_COURS'
      || feedback.statut === 'NON_SOUMIS';

  }


  /**
   * Vérifie si le feedback est sélectionné.
   */
  isSelected(
    feedback: FeedbackAdmin
  ): boolean {

    /**
     * Attention :
     * FeedbackAdmin.id est l'id du feedback.
     *
     * L'API d'envoi attend l'id du challenge.
     *
     * On récupère donc le challenge correspondant.
     */
    const challenge =
      this.findChallengeForFeedback(feedback);

    if (!challenge) {
      return false;
    }

    return this.selectedChallengeIds.has(
      challenge.challengeId
    );

  }


  /**
   * Trouve le challenge correspondant à un feedback.
   */
  private findChallengeForFeedback(
    feedback: FeedbackAdmin
  ): ChallengeReminder | undefined {

    return this.challenges.find(
      challenge =>
        challenge.challengeTitre === feedback.challenge
        &&
        `${challenge.prenom} ${challenge.nom}`
          .trim()
          .toLowerCase()
        === feedback.candidat.trim().toLowerCase()
    );

  }


  /**
   * Sélection / désélection d'un challenge.
   */
  toggleSelection(
    feedback: FeedbackAdmin,
    checked: boolean
  ): void {

    if (!this.isEligible(feedback)) {
      return;
    }

    const challenge =
      this.findChallengeForFeedback(feedback);

    if (!challenge) {
      return;
    }

    if (checked) {

      this.selectedChallengeIds.add(
        challenge.challengeId
      );

    } else {

      this.selectedChallengeIds.delete(
        challenge.challengeId
      );

    }

  }


  /**
   * Retourne les feedbacks actuellement éligibles
   * présents dans la page affichée.
   */
  private getEligibleFeedbacks(): FeedbackAdmin[] {

    return this.feedbacks.filter(
      feedback => this.isEligible(feedback)
    );

  }


  /**
   * Sélectionne/désélectionne tous les challenges
   * éligibles de la page.
   */
  toggleAllEligible(
    checked: boolean
  ): void {

    const eligibleFeedbacks =
      this.getEligibleFeedbacks();

    for (const feedback of eligibleFeedbacks) {

      const challenge =
        this.findChallengeForFeedback(feedback);

      if (!challenge) {
        continue;
      }

      if (checked) {

        this.selectedChallengeIds.add(
          challenge.challengeId
        );

      } else {

        this.selectedChallengeIds.delete(
          challenge.challengeId
        );

      }

    }

  }


  /**
   * Indique si tous les challenges éligibles
   * affichés sont sélectionnés.
   */
  allEligibleSelected(): boolean {

    const eligibleFeedbacks =
      this.getEligibleFeedbacks();

    if (eligibleFeedbacks.length === 0) {
      return false;
    }

    return eligibleFeedbacks.every(
      feedback => this.isSelected(feedback)
    );

  }


  /**
   * Indique si une partie des challenges éligibles
   * est sélectionnée.
   */
  someEligibleSelected(): boolean {

    const eligibleFeedbacks =
      this.getEligibleFeedbacks();

    const selectedCount =
      eligibleFeedbacks.filter(
        feedback => this.isSelected(feedback)
      ).length;

    return selectedCount > 0
      && selectedCount < eligibleFeedbacks.length;

  }


  /**
   * Sélection automatique selon le statut.
   *
   * EN_COURS => sélectionne tous les EN_COURS
   * NON_SOUMIS => sélectionne tous les NON_SOUMIS
   */
  selectByStatus(
    status: string
  ): void {

    if (!status) {
      return;
    }

    /**
     * On ne sélectionne que les challenges
     * réellement éligibles.
     */
    const matchingChallenges =
      this.challenges.filter(
        challenge =>
          challenge.statut === status
      );

    for (const challenge of matchingChallenges) {

      this.selectedChallengeIds.add(
        challenge.challengeId
      );

    }

    this.cdr.detectChanges();

  }


  /**
   * Envoie les emails uniquement aux challenges cochés.
   */
  sendSelectedEmails(): void {

    const challengeIds =
      Array.from(this.selectedChallengeIds);

    if (challengeIds.length === 0) {
      return;
    }

    const selectedChallenges =
      this.challenges.filter(
        challenge =>
          challengeIds.includes(
            challenge.challengeId
          )
          &&
          (
            challenge.statut === 'EN_COURS'
            ||
            challenge.statut === 'NON_SOUMIS'
          )
      );

    if (selectedChallenges.length === 0) {

      this.selectedChallengeIds.clear();

      return;
    }

    console.log(
      'Challenges envoyés au backend :',
      selectedChallenges
    );

    this.feedbackService
      .sendManualReminders(selectedChallenges)
      .subscribe({

        next: response => {

          console.log(
            'Emails envoyés',
            response
          );

          alert(response?.message || 'Les emails ont été envoyés avec succès');

          this.selectedChallengeIds.clear();

          this.loadChallenges();

          this.loadFeedbacks();

        },

        error: err => {

          console.error(
            'Erreur lors de l\'envoi des emails',
            err
          );

        }

      });
  }


  /**
   * Nettoyage de la sélection.
   *
   * Supprime les challenges :
   * - inexistants
   * - SOUMIS
   */
  private cleanSelection(): void {

    for (
      const challengeId
      of Array.from(this.selectedChallengeIds)
      ) {

      const challenge =
        this.challenges.find(
          c => c.challengeId === challengeId
        );

      if (
        !challenge
        ||
        (
          challenge.statut !== 'EN_COURS'
          &&
          challenge.statut !== 'NON_SOUMIS'
        )
      ) {

        this.selectedChallengeIds.delete(
          challengeId
        );

      }

    }

  }


  changePage(page: number): void {

    this.page = page;

    this.loadFeedbacks();

  }


  changeSize(size: number): void {

    this.size = size;

    this.page = 0;

    this.loadFeedbacks();

  }


  onSearch(value: string): void {

    clearTimeout(this.searchTimeout);

    this.searchTimeout = setTimeout(() => {

      this.search = value;

      this.page = 0;

      this.loadFeedbacks();

    }, 300);

  }


  changeStatus(value: string): void {

    this.statut =
      value === ''
        ? null
        : value;

    this.page = 0;

    this.loadFeedbacks();

  }


  changeDateDebut(value: string): void {

    this.dateDebut =
      value === ''
        ? null
        : value;

    this.page = 0;

    this.loadFeedbacks();

  }


  changeDateFin(value: string): void {

    this.dateFin =
      value === ''
        ? null
        : value;

    this.page = 0;

    this.loadFeedbacks();

  }


  previousPage(): void {

    if (this.page > 0) {

      this.page--;

      this.loadFeedbacks();

    }

  }


  nextPage(): void {

    if (this.page + 1 < this.totalPages) {

      this.page++;

      this.loadFeedbacks();

    }

  }


  openFeedback(id: number): void {

    this.feedbackService
      .getAdminFeedback(id)
      .subscribe({

        next: feedback => {

          this.selectedFeedback = feedback;

          this.showModal = true;

          this.cdr.detectChanges();

        },

        error: err => {

          console.error(
            'Erreur détail feedback',
            err
          );

        }

      });

  }


  closeModal(): void {

    this.showModal = false;

    this.selectedFeedback = undefined;

  }

}
