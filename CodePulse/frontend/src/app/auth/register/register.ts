import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [FormsModule, RouterLink],
  templateUrl: './register.html',
  styleUrl: './register.css'
})
export class RegisterComponent {

  registerRequest = {

    nom: '',
    prenom: '',
    email: '',
    password: ''

  };

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  register() {

    this.authService.register(this.registerRequest).subscribe({

      next: (response) => {

        alert(response.message);

        // Retour vers la page de connexion
        this.router.navigate(['/login']);

      },

      error: (error) => {

        if (error.error?.message) {
          alert(error.error.message);
        } else {
          alert("Erreur lors de l'inscription");
        }

      }

    });

  }

}
