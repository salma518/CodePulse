import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Feedback } from '../models/feedback';
import {FeedbackDetail} from '../models/feedback-detail';
import {FeedbackAdmin} from '../models/feedback-admin';
import {Page} from '../models/Page';
import {ChallengeReminder} from '../models/challengeReminder';

@Injectable({
  providedIn: 'root'
})
export class FeedbackService {

  private api = "http://localhost:8080/api/feedback";

  constructor(private http: HttpClient) {}

  create(feedback: Feedback): Observable<Feedback> {

    return this.http.post<Feedback>(this.api, feedback);

  }

  checkAccess(challengeId:number){

    return this.http.get<any>(`${this.api}/access/${challengeId}`);

  }

  getAll():Observable<Feedback[]>{

    return this.http.get<Feedback[]>(this.api);

  }

  getDetail(id:number):Observable<Feedback>{

    return this.http.get<Feedback>(`${this.api}/${id}/detail`);

  }

  saveDraft(feedback: Feedback) {

    return this.http.post<Feedback>(
      `${this.api}/draft`,
      feedback
    );

  }

  submit(feedback: Feedback) {

    return this.http.post<Feedback>(
      `${this.api}/submit`,
      feedback
    );

  }

  getByChallenge(challengeId: number): Observable<Feedback[]> {

    return this.http.get<Feedback[]>(

      `${this.api}/challenge/${challengeId}`

    );

  }

  getByUtilisateur(

    id:number,

    page:number,

    size:number,

    search:string

  ){

    return this.http.get<Page<Feedback>>(

      `${this.api}/utilisateur/${id}`,

      {

        params:{

          page: page +1,

          size,

          search

        }

      }

    );

  }

  getByCandidat(id:number){
    return this.http.get<Feedback[]>(
      `${this.api}/candidat/${id}`
    );
  }

  getDashboard(): Observable<any> {

    return this.http.get<any>(
      `${this.api}/dashboard`
    );
  }

  getAllFeedbacks() {
    return this.http.get<Feedback[]>(
      `${this.api}/manager`
    );
  }

  deleteFeedback(id: number) {
    return this.http.delete(
      `${this.api}/${id}`
    );
  }
  getMyFeedbacks(

    page:number,

    size:number,

    statut:string,

    search:string

  ):Observable<Page<Feedback>>{

    let params:any={

      page: page +1,
      size

    };

    if(statut && statut!='ALL'){

      params.statut = statut;

    }
    if (search){
      params.search = search;
    }

    return this.http.get<Page<Feedback>>(
      `${this.api}/me`,
      {params}
    );

  }

  getManagerFeedbacks(

    page:number,

    size:number,

    search:string,

    statut:string

  ):Observable<Page<Feedback>>{

    let params:any={

      page: page +1,

      size

    };

    if(search){

      params.search=search;

    }

    if(statut && statut!="ALL"){

      params.statut=statut;

    }

    return this.http.get<Page<Feedback>>(
      `${this.api}/manager`,
      {params}
    );

  }

  // ===========================
// Admin Feedback
// ===========================

  getAdminFeedbacks(
    page: number,
    size: number,
    search: string,
    statut: string | null
  ): Observable<Page<FeedbackAdmin>> {

    let params: any = {
      page: page +1,
      size
    };

    if (search) {
      params.search = search;
    }

    if (statut) {
      params.statut = statut;
    }

    return this.http.get<Page<FeedbackAdmin>>(
      `${this.api}/admin`,
      { params }
    );

  }

  getAdminFeedback(id: number): Observable<FeedbackDetail> {

    return this.http.get<FeedbackDetail>(
      `${this.api}/admin/${id}`
    );

  }

  getChallengesForReminder(): Observable<ChallengeReminder[]> {

    return this.http.get<ChallengeReminder[]>(
      `${this.api}/admin/challenges-reminder`
    );

  }


  sendManualReminders(
    challenges: ChallengeReminder[]
  ): Observable<any> {

    return this.http.post<any>(
      `${this.api}/admin/send-reminders`,
      challenges
    );

  }

}
