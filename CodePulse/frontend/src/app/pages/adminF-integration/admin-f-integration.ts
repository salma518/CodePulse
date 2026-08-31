import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';

import { IntegrationService } from '../../services/integration.service';
import { IntegrationStatus } from '../../models/integration-status';
import { IntegrationHistory } from '../../models/integration-history';
import {FormsModule} from '@angular/forms';
import {AdminFeedbackService} from '../../services/admin-feedback.service';
import {ChallengeReminder} from '../../models/challengeReminder';

@Component({
  selector: 'app-admin-f-integration',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './admin-f-integration.html',
  styleUrls: ['./admin-f-integration.css']
})
export class AdminFIntegrationComponent implements OnInit {

  status?: IntegrationStatus;

  history: IntegrationHistory[] = [];

  loading = false;

  error = '';

  page = 0;

  size = 10;

  search = '';

  totalPages = 0;

  totalElements = 0;

  challenges: ChallengeReminder[] = [];

  selectedStatus = 'ALL';

  sendingEmails = false;

  constructor(

    private integrationService: IntegrationService,
    private adminFeedbackService: AdminFeedbackService,

    private cdr: ChangeDetectorRef

  ) {}

  ngOnInit(): void {

    this.load();

  }

  load(): void {

    this.loading = true;

    this.error = '';

    this.integrationService.getStatus().subscribe({

      next: res => {

        this.status = res;

      },

      error: () => {

        this.error = 'Impossible de charger les statistiques.';

      }

    });

    this.integrationService.getHistory(

      this.page,

      this.size,

      this.search

    ).subscribe({

      next: res => {

        this.history = res.content;

        this.totalPages = res.totalPages;

        this.totalElements = res.totalElements;

        this.loading = false;

        this.cdr.detectChanges();

      },

      error: () => {

        this.loading = false;

        this.error = "Impossible de charger l'historique.";

      }

    });

  }

  nextPage(): void {

    if (this.page < this.totalPages - 1) {

      this.page++;

      this.load();

    }

  }

  previousPage(): void {

    if (this.page > 0) {

      this.page--;

      this.load();

    }

  }

  refresh(): void {

    this.load();

  }
}
