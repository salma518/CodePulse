import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { QuestionFeedbackService } from '../../services/question-feedback.service';
import { QuestionFeedback } from '../../models/question-feedback';
import {QuestionReponseAdmin} from '../../models/question-reponse-admin';

@Component({
  selector: 'app-admin-f-questions',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './admin-f-questions.html',
  styleUrl: './admin-f-questions.css'
})
export class AdminFQuestionsComponent implements OnInit {

  questions: QuestionFeedback[] = [];

  page = 0;
  size = 5;
  totalPages = 0;
  totalElements = 0;

  search = '';

  archived: boolean | null = false;

  showModal = false;

  editing = false;

  question: QuestionFeedback = {
    id: 0,
    libelle: '',
    type: 'NOTE',
    obligatoire: true,
    archived: false,
    deletable: true
  };

  showReponsesModal = false;

  reponsesQuestion: QuestionReponseAdmin[] = [];

  selectedQuestion: QuestionFeedback | null = null;

  loadingReponses = false;

  private searchTimeout: any;

  constructor(
    private service: QuestionFeedbackService,
  private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadQuestions();
    this.cdr.detectChanges();
  }

  loadQuestions(): void {

    this.service.getQuestions(
      this.page,
      this.size,
      this.search,
      this.archived
    ).subscribe({

      next: page => {


        this.questions = page.content;

        this.totalPages = page.totalPages;
        this.totalElements = page.totalElements;
        this.cdr.detectChanges();

      }

    });

  }

  onSearch(value: string): void {

    clearTimeout(this.searchTimeout);

    this.searchTimeout = setTimeout(() => {

      this.search = value;

      this.page = 0;

      this.loadQuestions();

    },300);

  }

  get startItem(): number {

    if (this.totalElements === 0) {

      return 0;

    }

    return this.page * this.size + 1;

  }

  get endItem(): number {

    return Math.min(

      (this.page + 1) * this.size,

      this.totalElements

    );

  }

  changePageSize():void{
    this.page = 0;
    this.loadQuestions();
  }

  changeArchive(value:boolean|null):void{

    this.archived = value;

    this.page = 0;

    this.loadQuestions();

  }

  previousPage():void{

    if(this.page>0){

      this.page--;

      this.loadQuestions();

    }

  }

  nextPage():void{

    if(this.page+1<this.totalPages){

      this.page++;

      this.loadQuestions();


    }

  }

  openAdd():void{

    this.editing = false;

    this.question = {

      id:0,

      libelle:'',

      type:'NOTE',

      obligatoire:true,

      archived:false,
      deletable: true

    };

    this.showModal = true;

  }

  openEdit(q:QuestionFeedback):void{

    this.editing = true;

    this.question = {...q};

    this.showModal = true;

  }

  closeModal():void{

    this.showModal = false;

  }

  save():void{

    if(this.editing){

      this.service.update(
        this.question.id,
        this.question
      ).subscribe(()=>{

        this.closeModal();

        this.loadQuestions();

      });

    }else{

      this.service.add(
        this.question
      ).subscribe(()=>{

        this.closeModal();

        this.loadQuestions();

      });

    }

  }

  archive(q:QuestionFeedback):void{

    if(!confirm("Archiver cette question ?")){

      return;

    }

    this.service.archive(q.id).subscribe(()=>{

      this.loadQuestions();

    });

  }

  restore(q:QuestionFeedback):void{

    this.service.restore(q.id).subscribe(()=>{

      this.loadQuestions();

    });

  }

  deleteD(question: QuestionFeedback): void {

    if(!confirm("Supprimer définitivement cette question ?")){
      return;
    }

    this.service.deleteD(question.id).subscribe({

      next: () => {

        this.loadQuestions();

      },

      error: err => {

        alert(
          err.error?.message ??
          "Cette question possède déjà des réponses et ne peut pas être supprimée."
        );

      }

    });

  }

  voirReponses(question: QuestionFeedback): void {

    this.selectedQuestion = question;

    this.reponsesQuestion = [];

    this.showReponsesModal = true;

    this.loadingReponses = true;

    this.service.getReponses(question.id).subscribe({

      next: reponses => {

        this.reponsesQuestion = reponses;

        this.loadingReponses = false;

        this.cdr.detectChanges();

      },

      error: err => {

        console.error(
          'Erreur récupération réponses',
          err
        );

        this.loadingReponses = false;
        this.cdr.detectChanges();

        alert(
          err.error?.message ??
          'Impossible de récupérer les réponses.'
        );

      }

    });

  }

  closeReponsesModal(): void {

    this.showReponsesModal = false;

    this.selectedQuestion = null;

    this.reponsesQuestion = [];

  }

}
