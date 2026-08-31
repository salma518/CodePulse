import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterModule } from '@angular/router';

@Component({
  selector: 'app-manager-sidebar',
  standalone: true,
  imports: [
    CommonModule,
    RouterModule
  ],
  templateUrl: './manager-sidebar.html',
  styleUrls: ['./manager-sidebar.css']
})
export class ManagerSidebarComponent {

  constructor(private router: Router) {}

  logout(): void {

    localStorage.removeItem('token');
    localStorage.removeItem('role');

    this.router.navigate(['/login']);

  }

}
