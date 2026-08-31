import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

import { Feedback } from '../../models/feedback';
import { FeedbackService } from '../../services/feedback.service';
import {PaginationComponent} from '../../components/pagination/pagination';

@Component({
  selector: 'app-admin-feedback',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    PaginationComponent
  ],
  templateUrl: './admin-feedbacks.html',
  styleUrls: ['./admin-feedbacks.css']
})
export class AdminFeedbackComponent implements OnInit {

  feedbacks: Feedback[] = [];

  loading = true;

  search = '';
  page = 0;

  size = 5;

  totalPages = 0;

  totalElements = 0;


  filter = 'ALL';

  submitted = 0;
  draft = 0;
  pending = 0;

  constructor(
    private feedbackService: FeedbackService,
    private router: Router,
    private cdr: ChangeDetectorRef
  ){}

  ngOnInit(): void {

    this.loadFeedbacks();

  }

  loadFeedbacks(){

    this.loading=true;

    this.feedbackService.getManagerFeedbacks(

      this.page,

      this.size,

      this.search,

      this.filter

    ).subscribe({

      next:response=>{

        this.feedbacks=response.content;

        this.totalPages=response.totalPages;

        this.totalElements=response.totalElements;

        this.submitted=
          this.feedbacks.filter(f=>f.statut=="SOUMIS").length;

        this.draft=
          this.feedbacks.filter(f=>f.statut=="EN_COURS").length;

        this.pending=
          this.feedbacks.filter(f=>f.statut=="NON_SOUMIS").length;

        this.loading=false;
        this.cdr.detectChanges();

      },

      error:()=>{

        this.loading=false;

      }

    });

  }

  onSearch(){

    this.page=0;

    this.loadFeedbacks();

  }

  onFilter(){

    this.page=0;

    this.loadFeedbacks();

  }

  changePage(page:number){

    this.page=page;

    this.loadFeedbacks();

  }

  changeSize(size: number){
    this.size = size;
    this.page=0;
    this.loadFeedbacks();
    this.cdr.detectChanges();
  }

  showDetail(feedback:Feedback){

    this.router.navigate([
      '/manager/feedbacks',
      feedback.id
    ]);

  }

}
