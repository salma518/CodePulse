import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { FeedbackService } from '../../services/feedback.service';

@Component({
  selector:'app-feedback',
  standalone:true,
  imports:[FormsModule],
  templateUrl:'./feedback.html',
  styleUrl:'./feedback.css'
})
export class FeedbackComponent{

  challengeId!:number;

  noteGlobale=5;

  commentaire='';

  statut='ENVOYE';

  message='';

  constructor(
    private route:ActivatedRoute,
    private service:FeedbackService,
    private router:Router){}

  ngOnInit(){

    this.challengeId=
      Number(this.route.snapshot.paramMap.get('id'));

  }

  envoyer(){

    this.service.create({

      challengeId:this.challengeId,

      noteGlobale:this.noteGlobale,

      commentaire:this.commentaire,

      statut:this.statut

    }).subscribe({

      next:()=>{

        this.message="Merci pour votre feedback.";

        this.router.navigate(['/candidat-dashboard']);

      },

      error:(err)=>{

        this.message=err.error.message;

      }

    });

  }

}
