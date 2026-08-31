import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';

import { DashboardService } from '../../services/dashboard.service';
import { Dashboard } from '../../models/dashboard';

import { ManagerStatCardComponent } from '../../components/manager-stat-card/manager-stat-card';
import { ManagerFeedbackChartComponent } from '../../components/manager-feedback-chart/manager-feedback-chart';
import { ManagerChallengeChartComponent } from '../../components/manager-challenge-chart/manager-challenge-chart';
import { ManagerFeedbackTableComponent } from '../../components/manager-feedback-table/manager-feedback-table';

@Component({
  selector: 'app-manager-dashboard-page',
  standalone: true,
  imports: [
    CommonModule,
    ManagerStatCardComponent,
    ManagerFeedbackChartComponent,
    ManagerChallengeChartComponent,
    ManagerFeedbackTableComponent
  ],
  templateUrl: './manager-dashboard-page.html',
  styleUrls: ['./manager-dashboard-page.css']
})
export class ManagerDashboardPageComponent implements OnInit {

  dashboard?: Dashboard;

  loading = true;

  error = '';

  constructor(
    private dashboardService: DashboardService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadDashboard();
  }

  loadDashboard(): void {

    this.loading = true;
    this.error = '';

    this.dashboardService.getDashboard().subscribe({

      next: (data: Dashboard) => {

        this.dashboard = data;

        this.loading = false;
        this.cdr.detectChanges();

      },

      error: (err) => {

        console.error(err);

        this.error = 'Impossible de charger le dashboard.';

        this.loading = false;

      }

    });

  }

  refresh(): void {
    this.loadDashboard();
  }

}
