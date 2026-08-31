import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';

import { FeedbackService } from '../../services/feedback.service';
import { QuestionFeedbackService } from '../../services/question-feedback.service';

import { QuestionFeedback } from '../../models/question-feedback';
import { Feedback } from '../../models/feedback';
import { ReponseFeedback } from '../../models/reponse-feedback';

@Component({
  selector: 'app-feedback',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './feedback.html',
  styleUrl: './feedback.css'
})
export class FeedbackComponent implements OnInit {

  challengeId!: number;

  questions: QuestionFeedback[] = [];

  loading = true;

  accessDenied = false;

  alreadySubmitted = false;

  feedback: Feedback = {
    challengeId: 0,
    noteGlobale: 5,
    commentaire: '',
    statut: 'Non_SOUMIS',
    reponses: []
  };

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private feedbackService: FeedbackService,
    private questionService: QuestionFeedbackService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
     console.log("FeedbackComponent créé");
    this.challengeId = Number(
      this.route.snapshot.paramMap.get('challengeId')
    );

    this.feedback.challengeId = this.challengeId;

    this.checkAccess();

  }

  private checkAccess(): void {

    this.feedbackService.checkAccess(this.challengeId)
      .subscribe({

        next: (response) => {
          console.log("Access : ", response);
          if (!response.authorized) {

            this.accessDenied = true;
            this.loading = false;
            return;

          }

          if (response.alreadySubmitted) {

            this.alreadySubmitted = true;
            this.loading = false;
            return;

          }

          this.loadQuestions();

        },

        error: () => {

          this.accessDenied = true;
          this.loading = false;

        }

      });

  }

  private loadQuestions(): void {

    console.log("Début loadQuestions");

    this.questionService.getRandomQuestions()
      .subscribe({

        next: (data) => {

          console.log("Questions reçues :", data);

          this.questions = data;

          this.feedback.reponses = data.map(q => ({
            questionId: q.id,
            question: q.libelle,
            type: q.type,
            valeur: ''
          }));

          console.log("Avant loading: ", this.loading)
          this.loading = false;
          this.cdr.detectChanges();

          console.log(" Après loading =", this.loading);

        },

        error: (err) => {

          console.log("Erreur", err);

          this.loading = false;

        }

      });

  }

  getResponse(questionId: number): ReponseFeedback {

    return this.feedback.reponses.find(r => r.questionId === questionId)!;

  }

  isFormValid(): boolean {

    // Vérifier les réponses obligatoires
    for (const question of this.questions) {

      if (!question.obligatoire) {
        continue;
      }

      const reponse = this.getResponse(question.id);

      if(!reponse){

        return false;

      }

      if(reponse.valeur === null || reponse.valeur === undefined){

        return false;

      }

      if(reponse.valeur.toString().trim() === ''){

        return false;

      }

    }

    // Vérifier le commentaire général
    if (!this.feedback.commentaire.trim()) {
      return false;
    }

    return true;

  }

  submit(): void {

    this.feedback.statut = 'SOUMIS';

    this.feedbackService.submit(this.feedback)

      .subscribe({

        next: () => {

          alert("Feedback envoyé.");

          this.router.navigate(['/candidat']);

        },

        error: err => {

          console.error(err);

        }

      });

  }

  saveDraft(): void {

    this.feedback.statut = 'EN_COURS';

    this.feedbackService.saveDraft(this.feedback)

      .subscribe({

        next: () => {

          alert("Brouillon enregistré.");
          this.router.navigate(['/candidat']);

        },

        error: err => {

          console.error(err);

        }

      });

  }

  setGlobalNote(note: number): void{
    this.feedback.noteGlobale = note;
  }

  setQuestionNote(questionId: number, note: number): void {

    this.getResponse(questionId).valeur = note.toString();

  }

  get progress(): number {

    let total = this.questions.length + 2;

    let completed = 0;

    if (this.feedback.commentaire.trim()) {
      completed++;
    }

    if (this.feedback.noteGlobale > 0) {
      completed++;
    }

    this.questions.forEach(q => {

      const r = this.getResponse(q.id);

      if (r && r.valeur && r.valeur.trim() !== '') {
        completed++;
      }

    });

    return Math.round((completed / total) * 100);

  }

}
