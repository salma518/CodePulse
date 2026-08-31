import {
  Component,
  Input,
  OnChanges,
  SimpleChanges,
  AfterViewInit
} from '@angular/core';

import { CommonModule } from '@angular/common';

import {
  Chart,
  ChartConfiguration,
  registerables
} from 'chart.js';

Chart.register(...registerables);

@Component({
  selector: 'app-manager-feedback-chart',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './manager-feedback-chart.html',
  styleUrls: ['./manager-feedback-chart.css']
})
export class ManagerFeedbackChartComponent
  implements AfterViewInit, OnChanges {

  @Input() labels: string[] = [];

  @Input() values: number[] = [];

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
      'feedbackChart'
    ) as HTMLCanvasElement;

    if (!canvas) return;

    const config: ChartConfiguration<'line'> = {

      type: 'line',

      data: {

        labels: this.labels,

        datasets: [

          {
            label: 'Feedbacks',

            data: this.values,

            borderColor: '#2563eb',

            backgroundColor: 'rgba(37,99,235,.15)',

            fill: true,

            tension: .35,

            borderWidth: 3,

            pointRadius: 4,

            pointBackgroundColor: '#2563eb'
          }

        ]

      },

      options: {

        responsive: true,

        maintainAspectRatio: false,

        plugins: {

          legend: {
            display: false
          }

        }

      }

    };

    this.chart = new Chart(canvas, config);

  }

  updateChart(): void {

    if (!this.chart) return;

    this.chart.data.labels = this.labels;

    this.chart.data.datasets[0].data = this.values;

    this.chart.update();

  }

}
