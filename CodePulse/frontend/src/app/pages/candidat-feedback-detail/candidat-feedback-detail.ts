import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterLink } from '@angular/router';

import { FeedbackService } from '../../services/feedback.service';
import { Feedback } from '../../models/feedback';

@Component({
  selector: 'app-candidat-feedback-detail',
  standalone: true,
  imports: [
    CommonModule,
    RouterLink
  ],
  templateUrl: './candidat-feedback-detail.html',
  styleUrls: ['./candidat-feedback-detail.css']
})
export class CandidatFeedbackDetailComponent implements OnInit {

  feedback?: Feedback;

  loading = true;

  constructor(
    private route: ActivatedRoute,
    private feedbackService: FeedbackService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {

    const id = Number(this.route.snapshot.paramMap.get('id'));

    this.feedbackService
      .getDetail(id)
      .subscribe({

        next: (data) => {

          this.feedback = data;

          this.loading = false;
          this.cdr.detectChanges();

        }

      });

  }

}
