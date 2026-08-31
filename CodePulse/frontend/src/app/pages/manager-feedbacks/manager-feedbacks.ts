import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { FeedbackService } from '../../services/feedback.service';
import { Feedback } from '../../models/feedback';
import {RouterLink} from '@angular/router';
import {PaginationComponent} from '../../components/pagination/pagination';

@Component({
  selector: 'app-manager-feedbacks',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    RouterLink,
    PaginationComponent
  ],
  templateUrl: './manager-feedbacks.html',
  styleUrls: ['./manager-feedbacks.css']
})
export class ManagerFeedbacksComponent implements OnInit {

  loading = true;

  feedbacks: Feedback[] = [];

  filteredFeedbacks: Feedback[] = [];

  searchText = '';

  selectedStatus = '';

  totalFeedbacks = 0;

  submittedCount = 0;

  draftCount = 0;

  averageNote = 0;

  page = 0;

  size = 5;

  totalPages = 0;

  totalElements = 0;


  private searchTimeout: any;

  constructor(
    private feedbackService: FeedbackService,
    private cdr: ChangeDetectorRef,
  ) {}


  ngOnInit(): void {
    this.loadFeedbacks();
    this.cdr.detectChanges();
  }

  onSearch(): void {

    clearTimeout(this.searchTimeout);

    this.searchTimeout = setTimeout(() => {

      this.page = 0;
      this.loadFeedbacks();

    }, 500);

  }

  onFilter(): void {

    this.page = 0;

    this.loadFeedbacks();

  }

  loadFeedbacks(): void {

    this.loading = true;

    this.feedbackService
      .getManagerFeedbacks(
        this.page,
        this.size,
        this.searchText,
        this.selectedStatus
      )
      .subscribe({

        next: response => {

          this.feedbacks = response.content;

          this.filteredFeedbacks = response.content;

          this.totalPages = response.totalPages;

          this.totalElements = response.totalElements;

          this.calculateKPIs();

          this.loading = false;

          this.cdr.detectChanges();

        },

        error:err=>{

          console.error(err);

          this.loading = false;

        }

      });

  }

  notSubmittedCount = 0;
  calculateKPIs(): void {

    this.totalFeedbacks = this.feedbacks.length;

    this.submittedCount =
      this.feedbacks.filter(f => f.statut === 'SOUMIS').length;

    this.notSubmittedCount =
      this.feedbacks.filter(f=> f.statut ==='NON_SOUMIS').length;

    this.draftCount =
      this.feedbacks.filter(f => f.statut === 'EN_COURS').length;

    const submitted =
      this.feedbacks.filter(f => f.noteGlobale != null);

    if (submitted.length > 0) {

      const total =
        submitted.reduce((sum, f) => sum + f.noteGlobale, 0);

      this.averageNote = total / submitted.length;

    } else {

      this.averageNote = 0;

    }

  }

  refresh(): void {
    this.page = 0;
    this.loadFeedbacks();
  }


  resetFilters(): void{
    this.searchText = '';
    this.selectedStatus = '';
    this.page = 0;
    this.loadFeedbacks();
  }

  changePage(page: number): void {

    this.page = page;

    this.loadFeedbacks();

  }

  changeSize(size: number){
    this.size = size;
    this.page=0;
    this.loadFeedbacks();
    this.cdr.detectChanges();
  }


}


