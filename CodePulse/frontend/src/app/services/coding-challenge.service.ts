import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CodingChallenge } from '../models/coding-challenge';

@Injectable({
  providedIn: 'root'
})
export class CodingChallengeService {

  private apiUrl = 'http://localhost:8080/api/challenges';

  constructor(private http: HttpClient) {}

  getAll(): Observable<CodingChallenge[]> {

    return this.http.get<CodingChallenge[]>(this.apiUrl);

  }

}
