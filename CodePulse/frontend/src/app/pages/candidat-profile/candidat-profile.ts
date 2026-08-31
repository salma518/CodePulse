import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import { UtilisateurService} from '../../services/utilisateur.service';
import {Utilisateur} from '../../models/utilisateur';

@Component({
  selector: 'app-candidat-profile',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './candidat-profile.html',
  styleUrls: ['./candidat-profile.css']
})
export class CandidatProfileComponent implements OnInit {

  utilisateur?: Utilisateur;

  loading = true;

  constructor(
    private utilisateurService: UtilisateurService,
  private cdr: ChangeDetectorRef
  ){}

  ngOnInit(): void {

    this.utilisateurService
      .getCurrentUser()
      .subscribe({

        next:(user)=>{

          this.utilisateur = user;

          this.loading = false;
          this.cdr.detectChanges();

        },

        error:()=>{

          this.loading = false;

        }

      });

  }

}
