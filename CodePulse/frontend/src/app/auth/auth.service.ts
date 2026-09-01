import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';


@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private api = "http://localhost:8080/api/auth";

  constructor(private http: HttpClient) {}

  login(data: any) {
    return this.http.post<any>(`${this.api}/login`, data);
  }

  register(data: any) {
    return this.http.post<any>(`${this.api}/register`, data);
  }

  // Sauvegarder le token
  saveToken(token: string) {
    localStorage.setItem("token", token);
  }

  // Récupérer le token
  getToken(): string | null {
    return localStorage.getItem("token");
  }

  // Déconnexion
  logout() {
    localStorage.removeItem("token");
  }

  // Vérifier si connecté
  isLoggedIn(): boolean {
    return this.getToken() != null;
  }

  createPassword(request: any) {
    return this.http.post(
      'http://localhost:8080/api/auth/create-password',
      request
    );
  }

  checkFirstLogin(email: string) {
    return this.http.get<boolean>(
      `${this.api}/check-first-login`,
      {
        params: { email }
      }
    );
  }

  getActivationInfo(token: string) {
    return this.http.get<{ email: string }>(
      `${this.api}/activation-info`,
      {
        params: { token }
      }
    );
  }
}
