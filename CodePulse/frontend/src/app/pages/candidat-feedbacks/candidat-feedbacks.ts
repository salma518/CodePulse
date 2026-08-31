import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

import { FeedbackService } from '../../services/feedback.service';
import { Feedback } from '../../models/feedback';
import {PaginationComponent} from '../../components/pagination/pagination';
import {FormsModule} from '@angular/forms';

@Component({
  selector: 'app-candidat-feedbacks',
  standalone: true,
  imports: [
    CommonModule,
    RouterModule,
    PaginationComponent,
    FormsModule
  ],
  templateUrl: './candidat-feedbacks.html',
  styleUrls: ['./candidat-feedbacks.css']
})
export class CandidatFeedbacksComponent implements OnInit {

  feedbacks: Feedback[] = [];

  submitted = 0;
  draft = 0;
  pending = 0;
  page = 0;

  size = 5;

  search = '';

  totalPages = 0;

  totalElements = 0;

  selectedFilter = 'ALL';

  loading = true;

  constructor(
    private feedbackService: FeedbackService,
    private cdr: ChangeDetectorRef
  ) {}



  ngOnInit(): void {

    this.loadFeedbacks();

    this.cdr.detectChanges();

  }

  loadFeedbacks(){

    this.loading = true;

    this.cdr.detectChanges();

    this.feedbackService
      .getMyFeedbacks(

        this.page,

        this.size,

        this.selectedFilter,
        this.search
      )
      .subscribe({

        next: page=>{

          this.feedbacks = page.content;
          console.log(this.feedbacks)

          this.totalPages = page.totalPages;

          this.totalElements = page.totalElements;

          this.calculateStats();

          this.loading = false;

          this.cdr.detectChanges();

        },

        error:()=>{

          this.loading=false;

        }

      });

  }

  filter(status:string){

    this.selectedFilter = status;

    this.page = 0;

    this.loadFeedbacks();

    this.cdr.detectChanges();

  }

  changePage(page:number){

    this.page = page;

    this.loadFeedbacks();

    this.cdr.detectChanges();

  }

  changeSize(size: number){
    this.size = size;
    this.page=0;
    this.loadFeedbacks();
    this.cdr.detectChanges();
  }

  calculateStats(){

    this.submitted = this.feedbacks.filter(

      f => f.statut === 'SOUMIS'

    ).length;

    this.draft = this.feedbacks.filter(

      f => f.statut === 'EN_COURS'

    ).length;

    this.pending = this.feedbacks.filter(

      f => f.statut === 'NON_SOUMIS'

    ).length;

  }



}
