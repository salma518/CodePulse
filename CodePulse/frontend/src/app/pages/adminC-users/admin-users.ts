import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { Utilisateur } from '../../models/utilisateur';
import { UtilisateurService } from '../../services/utilisateur.service';
import {PaginationComponent} from '../../components/pagination/pagination';

@Component({
  selector: 'app-admin-users',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    PaginationComponent
  ],
  templateUrl: './admin-users.html',
  styleUrls: ['./admin-users.css']
})
export class AdminUsersComponent implements OnInit {

  users: Utilisateur[] = [];

  loading = true;

  search = '';

  role = 'ALL';

  total = 0;

  candidats = 0;

  collaborateurs = 0;

  managers = 0;

  admins = 0;

  page = 0;

  size = 5;

  totalPages = 0;

  totalElements = 0;


  constructor(
    private utilisateurService: UtilisateurService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {

    this.loadUsers();

  }

  loadUsers(){

    this.loading=true;

    this.utilisateurService.getAll(

      this.page,

      this.size,

      this.search,

      this.role

    ).subscribe({

      next:response=>{

        this.users=response.content;

        this.totalPages=response.totalPages;

        this.totalElements=response.totalElements;

        this.total=response.totalElements;

        this.candidats=

          this.users.filter(

            u=>u.role==="CANDIDAT"

          ).length;

        this.collaborateurs=

          this.users.filter(

            u=>u.role==="COLLABORATEUR"

          ).length;

        this.managers=

          this.users.filter(

            u=>u.role==="MANAGER_RH"

          ).length;

        this.admins=

          this.users.filter(

            u=>

              u.role==="ADMIN_CHALLENGE"

              ||

              u.role==="ADMIN_FEEDBACK"

          ).length;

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

    this.loadUsers();

  }

  onRoleChange(){

    this.page=0;

    this.loadUsers();

  }

  changePage(page:number){

    this.page=page;

    this.loadUsers();
    this.cdr.detectChanges();

  }

  changeSize(size: number){
    this.size = size;
    this.page=0;
    this.loadUsers();
    this.cdr.detectChanges();
  }

}
