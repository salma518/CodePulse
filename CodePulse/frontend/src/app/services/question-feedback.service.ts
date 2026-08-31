import { Injectable } from '@angular/core';
import {HttpClient, HttpParams} from '@angular/common/http';
import { Observable } from 'rxjs';

import { QuestionFeedback } from '../models/question-feedback';
import {QuestionReponseAdmin} from '../models/question-reponse-admin';

@Injectable({
  providedIn: 'root'
})
export class QuestionFeedbackService {

  private api = 'http://localhost:8080/api/questions';

  constructor(private http: HttpClient) {}

  // ===========================
  // Candidat
  // ===========================

  getRandomQuestions(): Observable<QuestionFeedback[]> {

    return this.http.get<QuestionFeedback[]>(
      `${this.api}/random`
    );

  }

  // ===========================
  // Admin Feedback
  // ===========================

  getQuestions(
    page: number,
    size: number,
    search: string,
    archived: boolean | null
  ): Observable<any> {

    let params = new HttpParams()
      .set('page', page +1)
      .set('size', size);

    if (search) {
      params = params.set('search', search);
    }

    if (archived !== null) {
      params = params.set('archived', archived);
    }

    return this.http.get<any>(this.api, { params });

  }


  add(question:QuestionFeedback){

    return this.http.post<QuestionFeedback>(
      this.api,
      question
    );

  }

  update(id: number, question:QuestionFeedback){

    return this.http.put<QuestionFeedback>(
      `${this.api}/${id}`,
      question
    );

  }

  archive(id:number){

    return this.http.put(
      `${this.api}/${id}/archive`,
      {}
    );

  }

  restore(id:number){

    return this.http.put(
      `${this.api}/${id}/restore`,
      {}
    );

  }

  deleteD(id:number){

    return this.http.delete(
      `${this.api}/${id}`
    );

  }

  getReponses(questionId: number) {

    return this.http.get<QuestionReponseAdmin[]>(
      `${this.api}/${questionId}/reponses`
    );

  }

}
