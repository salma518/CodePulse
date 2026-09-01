import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-create-password',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './create-password.html',
  styleUrls: ['./create-password.css']
})
export class CreatePasswordComponent implements OnInit {

  email = '';

  password = '';

  confirmPassword = '';

  token = '';

  challengeId = '';

  loading = false;

  constructor(
    private route: ActivatedRoute,
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {

    this.route.queryParams.subscribe(params => {

      this.token = params['token'] || '';
      this.email = params['email'] || '';
      this.challengeId = params['challengeId'] || '';

      console.log('Token reçu :', this.token);
      console.log('Email reçu :', this.email);
      console.log('Challenge ID :', this.challengeId);

      if (!this.token) {

        alert('Lien d’activation invalide ou incomplet.');

        return;
      }

      if (!this.email) {

        alert('Email manquant dans le lien d’activation.');

        return;
      }

      this.checkFirstLogin();

    });

  }

  private checkFirstLogin(): void {

    if (!this.email) {
      return;
    }

    this.authService
      .checkFirstLogin(this.email)
      .subscribe({

        next: (firstLogin) => {

          if (!firstLogin) {

            alert(
              'Votre mot de passe est déjà créé.'
            );

            this.router.navigate(
              ['/login'],
              {
                queryParams: {
                  challengeId: this.challengeId
                }
              }
            );

          }

        },

        error: (error) => {

          console.error(
            'Erreur vérification premier login',
            error
          );

        }

      });
  }

  createPassword(): void {

    if (!this.token) {

      alert(
        'Le lien d’activation est invalide.'
      );

      return;
    }

    if (!this.password) {

      alert(
        'Veuillez saisir un mot de passe.'
      );

      return;
    }

    if (this.password !== this.confirmPassword) {

      alert(
        'Les mots de passe sont différents.'
      );

      return;
    }

    this.loading = true;

    this.authService
      .createPassword({

        token: this.token,

        email: this.email,

        password: this.password

      })
      .subscribe({

        next: () => {

          this.loading = false;

          alert(
            'Mot de passe créé avec succès.'
          );

          this.router.navigate(
            ['/login'],
            {
              queryParams: {
                challengeId: this.challengeId
              }
            }
          );

        },

        error: (error) => {

          this.loading = false;

          console.error(
            'Erreur création mot de passe',
            error
          );

          alert(
            error?.error?.message ||
            'Impossible de créer le mot de passe.'
          );

        }

      });

  }

}
