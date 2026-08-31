import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { CodingChallenge } from '../../models/coding-challenge';
import { CodingChallengeService } from '../../services/coding-challenge.service';
import { PaginationComponent } from '../../components/pagination/pagination';

@Component({
  selector: 'app-admin-challenge-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    PaginationComponent
  ],
  templateUrl: './admin-challenges.html',
  styleUrls: ['./admin-challenges.css']
})
export class AdminChallengeComponent implements OnInit {

  challenges: CodingChallenge[] = [];

  loading = true;

  search = '';

  page = 0;

  size = 5;

  totalPages = 0;

  totalElements = 0;

  total = 0;

  completed = 0;

  pending = 0;

  today = 0;

  constructor(
    private challengeService: CodingChallengeService,
    private cdr: ChangeDetectorRef
  ) {
  }

  ngOnInit(): void {

    this.loadChallenges();

  }

  loadChallenges() {

    this.loading = true;

    if (this.search.trim()) {

      this.challengeService.search(
        this.search,
        this.page,
        this.size
      ).subscribe({

        next: page => {

          this.challenges = page.content;

          this.totalPages = page.totalPages;

          this.totalElements = page.totalElements;

          this.computeStatistics();

          this.loading = false;
          this.cdr.detectChanges();

        }

      });

    } else {

      this.challengeService.getAll(
        this.page,
        this.size
      ).subscribe({

        next: page => {

          this.challenges = page.content;

          this.totalPages = page.totalPages;

          this.totalElements = page.totalElements;

          this.computeStatistics();

          this.loading = false;
          this.cdr.detectChanges();

        }

      });

    }

  }

  computeStatistics() {

    this.total = this.totalElements;

    this.completed = this.challenges.filter(
      c => c.dateCompletion
    ).length;

    this.pending = this.challenges.length - this.completed;

    const todayDate = new Date().toDateString();

    this.today = this.challenges.filter(c =>

      c.dateCompletion &&
      new Date(c.dateCompletion).toDateString() === todayDate

    ).length;

  }

  onSearch() {

    this.page = 0;

    this.loadChallenges();

  }

  changePage(page: number) {

    this.page = page;

    this.loadChallenges();

  }

  changeSize(size: number){
    this.size = size;
    this.page=0;
    this.loadChallenges();
    this.cdr.detectChanges();
  }

  refresh() {

    this.loadChallenges();

  }

}
