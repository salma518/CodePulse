import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterOutlet } from '@angular/router';

import { AdminFHeaderComponent } from '../../components/adminF-header/admin-f-header';
import { AdminFSidebarComponent } from '../../components/adminF-sidebar/admin-f-sidebar';

@Component({
  selector: 'app-admin-feedback-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    RouterOutlet,
    AdminFHeaderComponent,
    AdminFSidebarComponent
  ],
  templateUrl: './admin-feedback.html',
  styleUrl: './admin-feedback.css'
})
export class AdminFeedbackDashboardComponent {

  sidebarCollapsed = false;

  toggleSidebar(): void {
    this.sidebarCollapsed = !this.sidebarCollapsed;
  }

}
