import { Component, EventEmitter, Output } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-admin-f-header',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './admin-f-header.html',
  styleUrl: './admin-f-header.css'
})
export class AdminFHeaderComponent {

  @Output()
  toggleSidebar = new EventEmitter<void>();

  onToggleSidebar(): void {
    this.toggleSidebar.emit();
  }

}
