import {
  Component
} from '@angular/core';

import {
  RouterOutlet
} from '@angular/router';

import {
  ResponsableSidebarComponent
} from '../../components/responsable-sidebar/responsable-sidebar';

import {
  ResponsableHeaderComponent
} from '../../components/responsable-header/responsable-header';

@Component({
  selector: 'app-responsable-dashboard-page',
  standalone: true,
  imports: [
    ResponsableSidebarComponent,
    ResponsableHeaderComponent,
    RouterOutlet
  ],
  templateUrl: './responsable-dashboard-page.html',
  styleUrl: './responsable-dashboard-page.css'
})
export class ResponsableDashboardPageComponent {}
