import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface FeedbackRequest{

  challengeId:number;

  noteGlobale:number;

  commentaire:string;

  statut:string;

}

@Injectable({
  providedIn:'root'
})
export class FeedbackService {

  private api="http://localhost:8080/api/feedback";

  constructor(private http:HttpClient){}

  create(feedback:FeedbackRequest):Observable<any>{

    return this.http.post(this.api,feedback);

  }

}
