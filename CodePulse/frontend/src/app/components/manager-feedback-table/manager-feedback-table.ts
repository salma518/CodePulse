import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

import { Feedback } from '../../models/feedback';

@Component({
  selector: 'app-manager-feedback-table',
  standalone: true,
  imports: [
    CommonModule,
    RouterModule
  ],
  templateUrl: './manager-feedback-table.html',
  styleUrls: ['./manager-feedback-table.css']
})
export class ManagerFeedbackTableComponent {

  @Input() feedbacks: Feedback[] = [];

}
