import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink, Router } from '@angular/router';
import { AuthService } from '../auth.service';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, RouterLink],
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class Login {

  loginRequest = {
    email: '',
    password: ''
  };

  constructor(private authService: AuthService,
              private router: Router,
              private route: ActivatedRoute
              ) {}

  login() {

    const challengeId = this.route.snapshot.queryParamMap.get('challengeId');

    this.authService.login(this.loginRequest).subscribe({

      next:(response)=>{
        console.log(response);
        localStorage.setItem("token",response.token);
        localStorage.setItem(
          "user",
          JSON.stringify({
            nom: response.nom,
            prenom: response.prenom,
            email: response.email,
            role: response.role
          })
        );
        this.authService.saveToken(response.token);
        if (challengeId) {
          this.router.navigate(['/feedback', challengeId]);
          return;
        }
        //this.router.navigate(['/dashboard']);
        switch(response.role){

          case 'CANDIDAT':
            this.router.navigate(['/candidat']);
            break;

          case 'COLLABORATEUR':
            this.router.navigate(['/collaborateur-dashboard']);
            break;

          case 'MANAGER_RH':
            this.router.navigate(['/manager']);
            break;

          case 'ADMIN_CHALLENGE':
            this.router.navigate(['/admin']);
            break;

          case 'ADMIN_FEEDBACK':
            this.router.navigate(['/admin-feedback']);
            break;

          case 'RESPONSABLE':
            this.router.navigate(['/responsable']);
            break;
        }

      },

      error: (err) => {

        console.error('Erreur de connexion :', err);

        if (err.status === 403) {

          alert(
            err.error?.message ||
            'Votre compte est désactivé.'
          );

          return;
        }

        if (err.status === 401) {

          alert(
            err.error?.message ||
            'Email ou mot de passe incorrect.'
          );

          return;
        }

        alert(
          err.error?.message ||
          'Une erreur est survenue lors de la connexion.'
        );
      }

    });

  }

}
