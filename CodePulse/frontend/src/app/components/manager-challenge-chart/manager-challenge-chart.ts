import {
  Component,
  Input,
  AfterViewInit,
  OnChanges,
  SimpleChanges
} from '@angular/core';

import { CommonModule } from '@angular/common';

import {
  Chart,
  ChartConfiguration,
  registerables
} from 'chart.js';

Chart.register(...registerables);

@Component({
  selector: 'app-manager-challenge-chart',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './manager-challenge-chart.html',
  styleUrls: ['./manager-challenge-chart.css']
})
export class ManagerChallengeChartComponent
  implements AfterViewInit, OnChanges {

  @Input() termine = 0;

  @Input() enCours = 0;

  @Input() nonSoumis = 0;

  chart?: Chart;

  ngAfterViewInit(): void {
    this.createChart();
  }

  ngOnChanges(changes: SimpleChanges): void {

    if (this.chart) {
      this.updateChart();
    }

  }

  createChart(): void {

    const canvas = document.getElementById(
      'challengeChart'
    ) as HTMLCanvasElement;

    if (!canvas) return;

    const config: ChartConfiguration<'doughnut'> = {

      type: 'doughnut',

      data: {

        labels: [

          'Terminés',

          'En cours',

          'Non soumis'

        ],

        datasets: [

          {

            data: [

              this.termine,

              this.enCours,

              this.nonSoumis

            ],

            backgroundColor: [

              '#10b981',

              '#f59e0b',

              '#ef4444'

            ],

            borderWidth: 0

          }

        ]

      },

      options: {

        responsive: true,

        maintainAspectRatio: false,

        cutout: '70%',

        plugins: {

          legend: {

            position: 'bottom'

          }

        }

      }

    };

    this.chart = new Chart(canvas, config);

  }

  updateChart(): void {

    if (!this.chart) return;

    this.chart.data.datasets[0].data = [

      this.termine,

      this.enCours,

      this.nonSoumis

    ];

    this.chart.update();

  }

}
