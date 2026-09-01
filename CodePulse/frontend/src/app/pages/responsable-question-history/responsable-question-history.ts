import {
  Component,
  OnInit,
  inject,
  ChangeDetectorRef
} from '@angular/core';

import {
  FormsModule
} from '@angular/forms';

import {
  ResponsableService
} from '../../services/responsable.service';

import {
  QuestionHistory
} from '../../models/question-history';

import {
  Page
} from '../../models/Page';

import {
  PaginationComponent
} from '../../components/pagination/pagination';


@Component({
  selector: 'app-responsable-question-history',
  standalone: true,
  imports: [
    FormsModule,
    PaginationComponent
  ],
  templateUrl: './responsable-question-history.html',
  styleUrl: './responsable-question-history.css'
})
export class ResponsableQuestionHistoryComponent
  implements OnInit {

  // ============================================================
  // SERVICES
  // ============================================================

  private readonly service =
    inject(ResponsableService);

  private readonly cdr =
    inject(ChangeDetectorRef);


  // ============================================================
  // DONNÉES
  // ============================================================

  histories: QuestionHistory[] = [];


  // ============================================================
  // PAGINATION
  // ============================================================

  page = 0;

  size = 5;

  totalPages = 0;

  totalElements = 0;


  // ============================================================
  // FILTRES
  // ============================================================

  search = '';

  selectedAction = '';

  actions: string[] = [
    'CREATION',
    'MODIFICATION',
    'SUPPRESSION',
    'ARCHIVAGE'
  ];


  // ============================================================
  // ÉTAT
  // ============================================================

  loading = false;

  error = '';


  // ============================================================
  // INITIALISATION
  // ============================================================

  ngOnInit(): void {

    this.loadHistory();

  }


  // ============================================================
  // CHARGEMENT DE L'HISTORIQUE
  // ============================================================

  loadHistory(): void {

    this.loading = true;

    this.error = '';

    const search =
      this.search.trim();


    /*
     * S'il y a une action sélectionnée :
     *
     * GET /question-history/action
     *
     * Sinon :
     *
     * GET /question-history
     *
     * Dans les deux cas, la recherche est envoyée
     * au backend.
     */

    const request =
      this.selectedAction

        ? this.service.getQuestionHistoryByAction(
          this.selectedAction,
          this.page,
          this.size,
          search
        )

        : this.service.getQuestionHistory(
          this.page,
          this.size,
          search
        );


    request.subscribe({

      next: (
        response: Page<QuestionHistory>
      ) => {

        this.histories =
          response.content;

        this.totalPages =
          response.totalPages;

        this.totalElements =
          response.totalElements;

        this.loading = false;

        this.cdr.detectChanges();

      },

      error: error => {

        console.error(
          'Erreur historique questions',
          error
        );

        this.error =
          'Impossible de charger l’historique.';

        this.loading = false;

        this.cdr.detectChanges();

      }

    });

  }


  // ============================================================
  // RECHERCHE INSTANTANÉE
  // ============================================================

  onSearch(): void {

    /*
     * Dès que l'utilisateur tape une lettre,
     * on revient à la première page.
     */
    this.page = 0;


    /*
     * Appel API immédiat.
     */
    this.loadHistory();

  }


  // ============================================================
  // CHANGEMENT D'ACTION
  // ============================================================

  onActionChange(): void {

    this.page = 0;

    /*
     * L'action sélectionnée + la recherche actuelle
     * sont envoyées immédiatement à l'API.
     */
    this.loadHistory();

  }


  // ============================================================
  // PAGINATION
  // ============================================================

  goToPage(page: number): void {

    if (
      page < 0 ||
      page >= this.totalPages
    ) {
      return;
    }

    this.page = page;

    /*
     * Nouvel appel API.
     */
    this.loadHistory();

  }


  // ============================================================
  // CHANGEMENT DE TAILLE
  // ============================================================

  changeSize(size: number): void {

    this.size = size;

    this.page = 0;

    /*
     * Nouvel appel API.
     */
    this.loadHistory();

  }


  // ============================================================
  // ACTUALISER
  // ============================================================

  refresh(): void {

    /*
     * Recharge les données avec les filtres actuels.
     */
    this.loadHistory();

  }


  // ============================================================
  // RÉINITIALISER LES FILTRES
  // ============================================================

  clearFilters(): void {

    this.search = '';

    this.selectedAction = '';

    this.page = 0;

    /*
     * Appel API pour récupérer tout l'historique.
     */
    this.loadHistory();

  }


  // ============================================================
  // FORMAT ACTION
  // ============================================================

  formatAction(action: string): string {

    const labels: Record<string, string> = {

      CREATION: 'Création',

      MODIFICATION: 'Modification',

      SUPPRESSION: 'Suppression',

      ARCHIVAGE: 'Archivage'

    };

    return labels[action] || action;

  }


  // ============================================================
  // FORMAT DATE
  // ============================================================

  formatDate(date: string): string {

    if (!date) {
      return '—';
    }

    return new Intl.DateTimeFormat(
      'fr-FR',
      {
        dateStyle: 'short',
        timeStyle: 'short'
      }
    ).format(
      new Date(date)
    );

  }

  onSearchChange(): void {
    this.page = 0;
    this.loadHistory();
  }

  clearSearch(): void {
    this.search = '';
    this.page = 0;
    this.loadHistory();
  }

}
