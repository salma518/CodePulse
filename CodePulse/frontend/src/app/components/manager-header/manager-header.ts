import {
  Component,
  EventEmitter,
  Output
} from '@angular/core';

import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

@Component({
  selector: 'app-manager-header',
  standalone: true,
  imports: [
    CommonModule
  ],
  templateUrl: './manager-header.html',
  styleUrls: ['./manager-header.css']
})
export class ManagerHeaderComponent {

  @Output()
  refresh = new EventEmitter<void>();

  managerName = "Manager";

  constructor(private router: Router) {}

  onRefresh(): void {

    this.refresh.emit();

  }

  logout(): void {

    localStorage.removeItem('token');
    localStorage.removeItem('role');

    this.router.navigate(['/login']);

  }

}
