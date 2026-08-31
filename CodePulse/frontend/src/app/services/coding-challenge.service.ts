import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CodingChallenge } from '../models/coding-challenge';
import {Page} from '../models/Page';

@Injectable({
  providedIn: 'root'
})
export class CodingChallengeService {

  private apiUrl = 'http://localhost:8080/api/challenges';

  constructor(private http: HttpClient) {}

  getAll(
    page:number,
    size:number
  ){
    return this.http.get<Page<CodingChallenge>>(
      `${this.apiUrl}?page=${page+1}&size=${size}`
    );
  }

  getAllChallenges(): Observable<CodingChallenge[]> {

    return this.http.get<CodingChallenge[]>(this.apiUrl);

  }

  search(
    keyword:string,
    page:number,
    size:number
  ){
    return this.http.get<Page<CodingChallenge>>(
      `${this.apiUrl}/search?keyword=${keyword}&page=${page+1}&size=${size}`
    );
  }

  getMyChallenges() : Observable<CodingChallenge[]>{
    return this.http.get<CodingChallenge[]>(
      `${this.apiUrl}/me`
    );
  }

}
