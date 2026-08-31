import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink, RouterLinkActive } from '@angular/router';

@Component({
  selector: 'app-admin-f-sidebar',
  standalone: true,
  imports: [
    CommonModule,
    RouterLink,
    RouterLinkActive
  ],
  templateUrl: './admin-f-sidebar.html',
  styleUrl: './admin-f-sidebar.css'
})
export class AdminFSidebarComponent {

  @Input()
  collapsed = false;

}
