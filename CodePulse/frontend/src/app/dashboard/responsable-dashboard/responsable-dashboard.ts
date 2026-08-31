import {
  Component,
  OnInit,
  inject, ChangeDetectorRef
} from '@angular/core';

import {
  ResponsableService
} from '../../services/responsable.service';

import {
  ResponsableDashboard
} from '../../models/responsable-dashboard';
import {NotificationService} from '../../services/notification.service';
import {Router} from '@angular/router';

@Component({
  selector: 'app-responsable-dashboard',
  standalone: true,
  templateUrl: './responsable-dashboard.html',
  styleUrl: './responsable-dashboard.css'
})
export class ResponsableDashboardComponent
  implements OnInit {

  private readonly responsableService =
    inject(ResponsableService);

  dashboard: ResponsableDashboard | null = null;

  loading = false;

  error = '';
  constructor(
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadDashboard();
  }

  loadDashboard(): void {

    this.loading = true;
    this.error = '';

    /*
     * ACTION UI :
     * Actualisation du dashboard
     * => appel API systématique.
     */
    this.responsableService
      .getDashboard()
      .subscribe({

        next: data => {

          this.dashboard = data;

          this.loading = false;
          this.cdr.detectChanges();
        },

        error: error => {

          console.error(
            'Erreur dashboard responsable',
            error
          );

          this.error =
            'Impossible de charger le dashboard.';

          this.loading = false;
        }

      });
  }
}
