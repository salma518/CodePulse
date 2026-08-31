import {
  ChangeDetectorRef,
  Component,
  OnInit,
  inject
} from '@angular/core';

import { Router } from '@angular/router';

import { UtilisateurService } from '../../services/utilisateur.service';

import { Utilisateur } from '../../models/utilisateur';

@Component({
  selector: 'app-responsable-header',
  standalone: true,
  templateUrl: './responsable-header.html',
  styleUrl: './responsable-header.css'
})
export class ResponsableHeaderComponent implements OnInit {

  private readonly utilisateurService =
    inject(UtilisateurService);

  private readonly router =
    inject(Router);

  private readonly cdr =
    inject(ChangeDetectorRef);

  user: Utilisateur | null = null;

  loading = true;

  ngOnInit(): void {
    this.loadCurrentUser();
  }

  private loadCurrentUser(): void {

    this.loading = true;

    this.utilisateurService
      .getCurrentUser()
      .subscribe({

        next: user => {

          this.user = user;
          this.loading = false;

          this.cdr.detectChanges();
        },

        error: error => {

          console.error(
            'Erreur récupération utilisateur courant',
            error
          );

          this.loading = false;

          /*
           * Si le token n'est plus valide,
           * on retourne vers login.
           */
          if (
            error?.status === 401 ||
            error?.status === 403
          ) {
            localStorage.removeItem('token');

            this.router.navigate(['/login']);
          }

        }

      });
  }

  logout(): void {

    /*
     * Aucun endpoint /logout n'est fourni
     * dans le backend communiqué.
     *
     * On supprime donc le token côté frontend.
     *
     * Si tu ajoutes un endpoint backend logout,
     * il faudra remplacer cette partie par un appel API.
     */

    localStorage.removeItem('token');

    this.router.navigate(['/login']);
  }
}
