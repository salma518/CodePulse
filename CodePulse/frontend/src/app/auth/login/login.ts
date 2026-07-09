import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink, Router } from '@angular/router';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, RouterLink],
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class LoginComponent {

  loginRequest = {
    email: '',
    password: ''
  };

  constructor(private authService: AuthService,
              private router: Router
              ) {}

  login() {

    this.authService.login(this.loginRequest).subscribe({

      next:(response)=>{
        console.log(response);
        localStorage.setItem("token",response.token);
        this.authService.saveToken(response.token);
        this.router.navigate(['/dashboard']);

      },

      error:(err)=>{

        alert("Email ou mot de passe incorrect");

      }

    });

  }

}
