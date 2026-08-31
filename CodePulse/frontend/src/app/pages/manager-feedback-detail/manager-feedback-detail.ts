import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterModule } from '@angular/router';

import { FeedbackService } from '../../services/feedback.service';
import { Feedback } from '../../models/feedback';

@Component({
  selector: 'app-manager-feedback-detail',
  standalone: true,
  imports: [
    CommonModule,
    RouterModule
  ],
  templateUrl: './manager-feedback-detail.html',
  styleUrls: ['./manager-feedback-detail.css']
})
export class ManagerFeedbackDetailComponent implements OnInit {

  loading = true;

  feedback!: Feedback;

  constructor(
    private route: ActivatedRoute,
    private feedbackService: FeedbackService,
    private cdr: ChangeDetectorRef,
  ){}

  ngOnInit(): void {

    const id = Number(
      this.route.snapshot.paramMap.get('id')
    );

    this.feedbackService
      .getDetail(id)
      .subscribe({

        next: data => {

          console.log("Detail =", data);

          this.feedback = data;

          this.loading = false;
          this.cdr.detectChanges();

        },

        error: err => {

          console.error(err);

          this.loading = false;

        }

      });

  }

}
