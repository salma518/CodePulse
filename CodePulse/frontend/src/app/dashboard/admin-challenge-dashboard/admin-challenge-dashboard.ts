import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';

import { AdminSidebarComponent } from '../../components/adminC-sidebar/admin-sidebar';
import { AdminHeaderComponent } from '../../components/adminC-header/admin-header';

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [
    RouterOutlet,
    AdminSidebarComponent,
    AdminHeaderComponent
  ],
  templateUrl: './admin-challenge-dashboard.html',
  styleUrls: ['./admin-challenge-dashboard.css']
})
export class AdminDashboardComponent {

}
