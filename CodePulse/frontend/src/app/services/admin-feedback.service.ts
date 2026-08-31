import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";

@Injectable({
  providedIn: 'root'
})
export class AdminFeedbackService {

  private api="http://localhost:8080/api/feedback/admin";

  constructor(private http:HttpClient){}

  getFeedbacks(
    page:number,
    size:number,
    search:string,
    statut:string|null,
    dateDebut:string|null,
    dateFin:string|null
  ){

    return this.http.get<any>(
      this.api,{
        params:{
          page: page+1,
          size,
          search,
          statut:statut ?? '',
          dateDebut:dateDebut ?? '',
          dateFin:dateFin ?? ''
        }
      }
    );

  }

  getDetail(id:number){

    return this.http.get<any>(
      `${this.api}/${id}`
    );

  }


}
