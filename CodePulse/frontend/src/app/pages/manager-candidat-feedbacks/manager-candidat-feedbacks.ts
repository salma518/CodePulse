import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';

import { FeedbackService } from '../../services/feedback.service';
import { Feedback } from '../../models/feedback';
import {PaginationComponent} from '../../components/pagination/pagination';

@Component({
  selector: 'app-manager-candidat-feedbacks',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    RouterLink,
    PaginationComponent
  ],
  templateUrl: './manager-candidat-feedbacks.html',
  styleUrls: ['./manager-candidat-feedbacks.css']
})
export class ManagerCandidatFeedbacksComponent implements OnInit {

  loading = true;

  candidatId!: number;

  feedbacks: Feedback[] = [];

  filteredFeedbacks: Feedback[] = [];

  searchText = '';

  candidatNom = '';

  totalFeedbacks = 0;

  submittedCount = 0;

  draftCount = 0;

  notSubmittedCount = 0;

  averageNote = 0;

  page = 0;

  size = 5;

  totalPages = 0;

  totalElements = 0;

  private searchTimeout:any;

  constructor(
    private route: ActivatedRoute,
    private feedbackService: FeedbackService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {

    this.candidatId = Number(
      this.route.snapshot.paramMap.get('id')
    );

    this.loadFeedbacks();

  }

  // ====================================================
  // Chargement
  // ====================================================

  loadFeedbacks(){

    this.loading = true;

    this.feedbackService

      .getByUtilisateur(

        this.candidatId,

        this.page,

        this.size,

        this.searchText

      )

      .subscribe({

        next:page=>{

          this.feedbacks = page.content;

          this.totalPages = page.totalPages;

          this.totalElements = page.totalElements;

          if(page.content.length){

            this.candidatNom =

              page.content[0].candidat ?? 'Candidat';

          }

          this.calculateKPIs();

          this.loading = false;
          this.cdr.detectChanges();

        },

        error:()=>{

          this.loading=false;

        }

      });

  }

  onSearch(){

    clearTimeout(this.searchTimeout);

    this.searchTimeout = setTimeout(()=>{

      this.page = 0;

      this.loadFeedbacks();

    },300);

  }

  changePage(page:number){

    this.page = page;

    this.loadFeedbacks();

  }

  changeSize(size: number){
    this.size = size;
    this.page=0;
    this.loadFeedbacks();
    this.cdr.detectChanges();
  }
  // ====================================================
  // KPI
  // ====================================================

  calculateKPIs(): void {

    this.totalFeedbacks = this.feedbacks.length;

    this.submittedCount =
      this.feedbacks.filter(
        f => f.statut === 'SOUMIS'
      ).length;

    this.draftCount =
      this.feedbacks.filter(
        f => f.statut === 'EN_COURS'
      ).length;

    this.notSubmittedCount =
      this.feedbacks.filter(
        f => f.statut === 'NON_SOUMIS'
      ).length;

    const notes =
      this.feedbacks.filter(
        f => f.noteGlobale != null
      );

    if (notes.length > 0) {

      const somme =
        notes.reduce(
          (s, f) => s + f.noteGlobale,
          0
        );

      this.averageNote =
        somme / notes.length;

    } else {

      this.averageNote = 0;

    }

  }

  // ====================================================
  // Recherche
  // ====================================================

  filterFeedbacks(): void {

    const search =
      this.searchText.toLowerCase();

    this.filteredFeedbacks =
      this.feedbacks.filter(f => {

        const challenge =
          (f.challenge ?? '')
            .toLowerCase();

        const commentaire =
          (f.commentaire ?? '')
            .toLowerCase();

        return (

          search === '' ||

          challenge.includes(search) ||

          commentaire.includes(search)

        );

      });

  }

  // ====================================================
  // Réinitialiser
  // ====================================================

  resetFilters(): void {

    this.searchText = '';

    this.page = 0;

    this.loadFeedbacks();

  }

  refresh(): void {

    this.loadFeedbacks();

  }

}
