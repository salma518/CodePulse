import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';

import {
  ChartConfiguration,
  ChartData,
  ChartType
} from 'chart.js';

import { BaseChartDirective } from 'ng2-charts';

import { FeedbackService } from '../../services/feedback.service';

@Component({
  selector: 'app-admin-f-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    BaseChartDirective
  ],
  templateUrl: './admin-f-dashboard.html',
  styleUrls: ['./admin-f-dashboard.css']
})
export class AdminFDashboardComponent implements OnInit {

  loading = true;

  dashboard: any;

  constructor(
    private feedbackService: FeedbackService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {

    this.loadDashboard();

  }

  loadDashboard(): void {

    this.loading = true;

    this.feedbackService.getDashboard().subscribe({

      next: (data) => {

        this.dashboard = data;

        this.initCharts();

        this.loading = false;
        this.cdr.detectChanges();

      },

      error: (err) => {

        console.error(err);

        this.loading = false;

      }

    });

  }

  // ===========================
  // LINE CHART
  // ===========================

  lineChartType: 'line' = 'line';

  lineChartData: ChartData<'line'> = {

    labels: [],

    datasets: []

  };

  lineChartOptions: ChartConfiguration<'line'>['options'] = {

    responsive: true,

    maintainAspectRatio: false,

    plugins: {

      legend: {

        display: true

      }

    }

  };

  // ===========================
  // PIE CHART
  // ===========================

  pieChartType: 'pie' = 'pie';

  pieChartData: ChartData<'pie'> = {

    labels: [],

    datasets: []

  };

  pieChartOptions: ChartConfiguration<'pie'>['options'] = {

    responsive: true,

    maintainAspectRatio: false,

    plugins: {

      legend: {

        position: 'bottom'

      }

    }

  };

  // ===========================
  // INITIALISATION
  // ===========================

  initCharts(): void {

    if (!this.dashboard) {

      return;

    }

    // Evolution des feedbacks

    this.lineChartData = {

      labels: this.dashboard.evolutionLabels,

      datasets: [

        {

          label: 'Feedbacks',

          data: this.dashboard.evolutionValues,

          tension: 0.4,

          fill: true,

          borderWidth: 3

        }

      ]

    };

    // Répartition des statuts

    this.pieChartData = {

      labels: [

        'Soumis',

        'Brouillons'

      ],

      datasets: [

        {

          data: [

            this.dashboard.nbSoumis,

            this.dashboard.nbBrouillons

          ]

        }

      ]

    };

  }

}
