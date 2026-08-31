import {
  Component
} from '@angular/core';

import {
  RouterLink,
  RouterLinkActive
} from '@angular/router';

@Component({
  selector: 'app-responsable-sidebar',
  standalone: true,
  imports: [
    RouterLink,
    RouterLinkActive
  ],
  templateUrl: './responsable-sidebar.html',
  styleUrl: './responsable-sidebar.css'
})
export class ResponsableSidebarComponent {}
