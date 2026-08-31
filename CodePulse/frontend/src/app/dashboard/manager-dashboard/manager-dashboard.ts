import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';

import { ManagerSidebarComponent } from '../../components/manager-sidebar/manager-sidebar';
import { ManagerHeaderComponent } from '../../components/manager-header/manager-header';

@Component({
  selector: 'app-manager-dashboard',
  standalone: true,
  imports: [
    RouterOutlet,
    ManagerSidebarComponent,
    ManagerHeaderComponent
  ],
  templateUrl: './manager-dashboard.html',
  styleUrls: ['./manager-dashboard.css']
})
export class ManagerDashboardComponent {

}
