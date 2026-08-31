import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';

import { UtilisateurService } from '../../services/utilisateur.service';
import { Utilisateur } from '../../models/utilisateur';
import {PaginationComponent} from '../../components/pagination/pagination';

@Component({
  selector: 'app-manager-candidats',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    RouterLink,
    PaginationComponent
  ],
  templateUrl: './manager-candidats.html',
  styleUrls: ['./manager-candidats.css']
})
export class ManagerCandidatsComponent implements OnInit {

  loading = true;

  candidats: Utilisateur[] = [];



  searchText = '';

  selectedStatus = '';

  totalCandidats = 0;
  page = 0;

  size = 5;

  totalPages = 0;

  totalElements = 0;

  constructor(
    private utilisateurService: UtilisateurService,
    private cdr: ChangeDetectorRef
  ) {}


  ngOnInit(): void {

    this.loadCandidats();
    this.cdr.detectChanges();

  }

  loadCandidats(): void {

    this.loading = true;

    this.utilisateurService
      .getCandidats(
        this.page,
        this.size,
        this.searchText
      )
      .subscribe({

        next: page => {

          this.candidats = page.content;

          this.totalPages = page.totalPages;

          this.totalElements = page.totalElements;

          this.calculateKPIs();

          this.loading = false;

          this.cdr.detectChanges();

        },

        error: err => {

          console.error(err);

          this.loading = false;

        }

      });

  }

  calculateKPIs(): void {

    this.totalCandidats = this.totalElements;

  }


  resetFilters(): void {

    this.searchText = '';

    this.selectedStatus = '';

    this.candidats;

  }

  refresh(): void {

    this.loadCandidats();

  }
  private searchTimeout:any
  onSearch(){

    clearTimeout(this.searchTimeout);

    this.searchTimeout = setTimeout(() => {

      this.page = 0;

      this.loadCandidats();

    },300);


  }

  changePage(page:number){

    this.page = page;

    this.loadCandidats();

  }
  changeSize(size: number){
    this.size = size;
    this.page=0;
    this.loadCandidats();
    this.cdr.detectChanges();
  }

}
