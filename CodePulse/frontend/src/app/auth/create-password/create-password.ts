import { Component } from '@angular/core';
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
export class CreatePasswordComponent {

  email = '';

  password = '';

  confirmPassword = '';

  challengeId = '';

  constructor(
    private route: ActivatedRoute,
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit() {

    this.email =
      this.route.snapshot.queryParamMap.get('email') || '';

    this.challengeId =
      this.route.snapshot.queryParamMap.get('challengeId') || '';

    this.authService.checkFirstLogin(this.email)
      .subscribe({

        next: (firstLogin) => {

          if(!firstLogin){

            alert("Votre mot de passe est déjà créé.");

            this.router.navigate(
              ['/login'],
              {
                queryParams:{
                  challengeId:this.challengeId
                }
              }
            );

          }

        }

      });

  }

  createPassword(){

    if(this.password !== this.confirmPassword){

      alert("Les mots de passe sont différents");

      return;

    }

    this.authService.createPassword({

      email:this.email,

      password:this.password

    }).subscribe({

      next:()=>{

        alert("Mot de passe créé avec succès");

        this.router.navigate(
          ['/login'],
          {
            queryParams:{
              challengeId:this.challengeId
            }
          }
        );
      },

      error:()=>{

        alert("Erreur");

      }

    });

  }

}
