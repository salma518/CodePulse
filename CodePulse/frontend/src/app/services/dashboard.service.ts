import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Dashboard } from '../models/dashboard';

@Injectable({
  providedIn:'root'
})
export class DashboardService {
  private api="http://localhost:8080/api/dashboard-rh";

  constructor(private http:HttpClient){}

  getDashboard():Observable<Dashboard>{

    return this.http.get<Dashboard>(this.api);

  }

}
