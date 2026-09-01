import {
  Injectable,
  inject
} from '@angular/core';

import {
  HttpClient,
  HttpParams
} from '@angular/common/http';

import {
  Observable
} from 'rxjs';

import {
  ResponsableDashboard
} from '../models/responsable-dashboard';

import {
  QuestionHistory
} from '../models/question-history';

import {
  Page
} from '../models/Page';

import {
  Utilisateur
} from '../models/utilisateur';

@Injectable({
  providedIn: 'root'
})
export class ResponsableService {

  private readonly http =
    inject(HttpClient);

  private readonly apiUrl =
    'http://localhost:8080/api';

  // ============================================================
  // DASHBOARD
  // ============================================================

  getDashboard():
    Observable<ResponsableDashboard> {

    return this.http.get<ResponsableDashboard>(
      `${this.apiUrl}/responsable/dashboard`
    );
  }

  // ============================================================
  // UTILISATEURS
  // ============================================================

  getUsers(
    frontendPage: number,
    size: number,
    search: string = '',
    role?: string,
    actif?:boolean
  ): Observable<Page<Utilisateur>> {
    let params =
      new HttpParams()
        .set(
          'page',
          frontendPage + 1
        )
        .set(
          'size',
          size
        );

    if (search.trim()) {

      params =
        params.set(
          'search',
          search.trim()
        );
    }

    if (role) {

      params =
        params.set(
          'role',
          role
        );
    }

    if (actif !== undefined){
      params = params.set('actif', actif.toString());
    }

    return this.http.get<Page<Utilisateur>>(
      `${this.apiUrl}/utilisateurs`,
      {
        params
      }
    );
  }

  getUser(
    id: number
  ): Observable<Utilisateur> {

    return this.http.get<Utilisateur>(
      `${this.apiUrl}/utilisateurs/${id}`
    );
  }

  createUser(
    user: {
      nom: string;
      prenom: string;
      email: string;
      role: string;
    }
  ): Observable<Utilisateur> {

    return this.http.post<Utilisateur>(
      `${this.apiUrl}/utilisateurs/responsable`,
      user
    );
  }

  updateUser(
    id: number,
    user: Utilisateur
  ): Observable<Utilisateur> {

    return this.http.put<Utilisateur>(
      `${this.apiUrl}/utilisateurs/${id}`,
      user
    );
  }

  deleteUser(
    id: number
  ): Observable<void> {

    return this.http.delete<void>(
      `${this.apiUrl}/utilisateurs/${id}`
    );
  }

  archiveUser(
    id: number
  ): Observable<void> {

    return this.http.patch<void>(
      `${this.apiUrl}/utilisateurs/${id}/archive`,
      {}
    );
  }

  getArchivedUsers(
    frontendPage: number,
    size: number,
    search: string = '',
    role?: string
  ): Observable<Page<Utilisateur>> {

    let params =
      new HttpParams()
        .set('page', frontendPage + 1)
        .set('size', size);

    if (search.trim()) {
      params =
        params.set(
          'search',
          search.trim()
        );
    }

    if (role) {
      params =
        params.set(
          'role',
          role
        );
    }

    return this.http.get<Page<Utilisateur>>(
      `${this.apiUrl}/utilisateurs/archives`,
      {
        params
      }
    );
  }

  restoreUser(
    id: number
  ): Observable<void> {

    return this.http.patch<void>(
      `${this.apiUrl}/utilisateurs/${id}/restore`,
      {}
    );
  }

  toggleActivation(
    id: number
  ): Observable<void> {

    return this.http.patch<void>(
      `${this.apiUrl}/utilisateurs/${id}/activation`,
      {}
    );
  }

  // ============================================================
  // HISTORIQUE QUESTIONS
  // ============================================================

// ============================================================
// HISTORIQUE QUESTIONS
// ============================================================

  getQuestionHistory(
    page: number,
    size: number,
    search: string = ''
  ): Observable<Page<QuestionHistory>> {

    let params =
      new HttpParams()
        .set('page', page + 1)
        .set('size', size);

    if (search.trim()) {

      params =
        params.set(
          'search',
          search.trim()
        );
    }

    return this.http.get<Page<QuestionHistory>>(
      `${this.apiUrl}/responsable/question-history`,
      {
        params
      }
    );
  }


  getQuestionHistoryByAction(
    action: string,
    page: number,
    size: number,
    search: string = ''
  ): Observable<Page<QuestionHistory>> {

    let params =
      new HttpParams()
        .set('action', action)
        .set('page', page + 1)
        .set('size', size);

    if (search.trim()) {

      params =
        params.set(
          'search',
          search.trim()
        );
    }

    return this.http.get<Page<QuestionHistory>>(
      `${this.apiUrl}/responsable/question-history/action`,
      {
        params
      }
    );
  }

}
