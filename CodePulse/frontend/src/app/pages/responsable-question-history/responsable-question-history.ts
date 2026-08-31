import {
  Component,
  OnInit,
  inject, ChangeDetectorRef
} from '@angular/core';

import {
  FormsModule,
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
import {PaginationComponent} from '../../components/pagination/pagination';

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

  private readonly service =
    inject(ResponsableService);

  histories: QuestionHistory[] = [];

  page = 0;

  size = 5;

  totalPages = 0;

  totalElements = 0;

  selectedAction = '';

  loading = false;

  error = '';

  constructor(
    private cdr: ChangeDetectorRef
  ) {}
  actions: string[] = [
    'CREATION',
    'MODIFICATION',
    'SUPPRESSION',
    'ARCHIVAGE'
  ];

  ngOnInit(): void {
    this.loadHistory();
  }

  loadHistory(): void {

    this.loading = true;
    this.error = '';

    const request =
      this.selectedAction

        ? this.service.getQuestionHistoryByAction(
          this.selectedAction,
          this.page,
          this.size
        )

        : this.service.getQuestionHistory(
          this.page,
          this.size
        );

    request.subscribe({

      next: (response: Page<QuestionHistory>) => {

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
      }

    });
  }

  onActionChange(): void {

    this.page = 0;
    this.loadHistory();
  }

  goToPage(page: number): void {

    if (
      page < 0 ||
      page >= this.totalPages
    ) {
      return;
    }

    this.page = page;

    this.loadHistory();
  }

  changeSize(size: number): void {

    this.size = size;

    this.page = 0;

    this.loadHistory();

  }

  formatAction(action: string): string {

    const labels: Record<string, string> = {

      CREATION: 'Création',

      MODIFICATION: 'Modification',

      SUPPRESSION: 'Suppression',

      ARCHIVAGE: 'Archivage'

    };

    return labels[action] || action;
  }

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
}
