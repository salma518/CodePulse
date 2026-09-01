import {
  Component,
  OnInit,
  inject,
  ChangeDetectorRef
} from '@angular/core';

import {
  ResponsableService
} from '../../services/responsable.service';

import {
  ResponsableDashboard
} from '../../models/responsable-dashboard';

import {
  BaseChartDirective
} from 'ng2-charts';

import {
  Chart,
  ChartConfiguration,
  ChartData,
  registerables
} from 'chart.js';

Chart.register(...registerables);

@Component({
  selector: 'app-responsable-dashboard',
  standalone: true,
  imports: [
    BaseChartDirective
  ],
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

    this.responsableService
      .getDashboard()
      .subscribe({

        next: data => {

          this.dashboard = data;

          this.updateCharts();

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

          this.cdr.detectChanges();
        }

      });
  }

  /*
   * =====================================================
   * GRAPHIQUE 1
   * Répartition des utilisateurs
   * =====================================================
   */

  userChartData: ChartData<'doughnut'> = {
    labels: [
      'Candidats',
      'Managers RH',
      'Admins Feedback',
      'Admins Challenge'
    ],
    datasets: [
      {
        data: [0, 0, 0, 0]
      }
    ]
  };

  userChartOptions: ChartConfiguration<'doughnut'>['options'] = {
    responsive: true,
    maintainAspectRatio: false,

    plugins: {
      legend: {
        position: 'bottom'
      }
    }
  };


  /*
   * =====================================================
   * GRAPHIQUE 2
   * Ressources de la plateforme
   * =====================================================
   */

  resourceChartData: ChartData<'bar'> = {
    labels: [
      'Feedbacks',
      'Challenges',
      'Questions actives',
      'Questions archivées',
      'Historique questions'
    ],

    datasets: [
      {
        label: 'Nombre',
        data: [0, 0, 0, 0, 0],
        borderRadius: 8,
        maxBarThickness: 45
      }
    ]
  };

  resourceChartOptions: ChartConfiguration<'bar'>['options'] = {

    responsive: true,
    maintainAspectRatio: false,

    plugins: {
      legend: {
        display: false
      }
    },

    scales: {
      y: {
        beginAtZero: true,

        ticks: {
          precision: 0
        }
      }
    }
  };


  /*
   * =====================================================
   * GRAPHIQUE 3
   * Vue générale
   * =====================================================
   */

  overviewChartData: ChartData<'bar'> = {
    labels: [
      'Utilisateurs',
      'Candidats',
      'Managers',
      'Feedbacks',
      'Challenges'
    ],

    datasets: [
      {
        label: 'Total',
        data: [0, 0, 0, 0, 0],
        borderRadius: 8,
        maxBarThickness: 55
      }
    ]
  };

  overviewChartOptions: ChartConfiguration<'bar'>['options'] = {

    responsive: true,
    maintainAspectRatio: false,

    plugins: {
      legend: {
        display: false
      }
    },

    scales: {
      y: {
        beginAtZero: true,

        ticks: {
          precision: 0
        }
      }
    }
  };


  /*
   * =====================================================
   * Mise à jour des graphiques
   * =====================================================
   */

  private updateCharts(): void {

    if (!this.dashboard) {
      return;
    }

    /*
     * Graphique utilisateurs
     */

    this.userChartData = {

      labels: [
        'Candidats',
        'Managers RH',
        'Admins Feedback',
        'Admins Challenge'
      ],

      datasets: [
        {
          data: [
            this.dashboard.totalCandidats,
            this.dashboard.totalManagers,
            this.dashboard.totalAdminFeedback,
            this.dashboard.totalAdminChallenge
          ]
        }
      ]

    };


    /*
     * Graphique ressources
     */

    this.resourceChartData = {

      labels: [
        'Feedbacks',
        'Challenges',
        'Questions actives',
        'Questions archivées',
        'Historique questions'
      ],

      datasets: [
        {
          label: 'Nombre',

          data: [
            this.dashboard.totalFeedbacks,
            this.dashboard.totalChallenges,
            this.dashboard.totalQuestions,
            this.dashboard.totalQuestionsArchivees,
            this.dashboard.totalHistoriqueQuestions
          ],

          borderRadius: 8,
          maxBarThickness: 45
        }
      ]

    };


    /*
     * Graphique overview
     */

    this.overviewChartData = {

      labels: [
        'Utilisateurs',
        'Candidats',
        'Managers',
        'Feedbacks',
        'Challenges'
      ],

      datasets: [
        {
          label: 'Total',

          data: [
            this.dashboard.totalUtilisateurs,
            this.dashboard.totalCandidats,
            this.dashboard.totalManagers,
            this.dashboard.totalFeedbacks,
            this.dashboard.totalChallenges
          ],

          borderRadius: 8,
          maxBarThickness: 55
        }
      ]

    };

  }

}
