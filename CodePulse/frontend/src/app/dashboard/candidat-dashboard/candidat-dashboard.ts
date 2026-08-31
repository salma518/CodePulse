import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterOutlet } from '@angular/router';

import { CandidatSidebarComponent } from '../../components/candidat-sidebar/candidat-sidebar';
import { CandidatHeaderComponent } from '../../components/candidat-header/candidat-header';

@Component({
  selector: 'app-candidat-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    RouterOutlet,
    CandidatSidebarComponent,
    CandidatHeaderComponent
  ],
  templateUrl: './candidat-dashboard.html',
  styleUrls: ['./candidat-dashboard.css']
})
export class CandidatDashboardComponent {

}
