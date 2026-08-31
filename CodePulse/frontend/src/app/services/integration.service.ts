import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { IntegrationStatus } from '../models/integration-status';
import { IntegrationHistory } from '../models/integration-history';
import { Page } from '../models/Page';

@Injectable({
  providedIn: 'root'
})
export class IntegrationService {

  private api = 'http://localhost:8080/api/integration';

  constructor(private http: HttpClient) {}

  getStatus(): Observable<IntegrationStatus> {
    return this.http.get<IntegrationStatus>(
      `${this.api}/status`
    );
  }

  getHistory(
    page: number,
    size: number,
    search: string
  ): Observable<Page<IntegrationHistory>> {

    return this.http.get<Page<IntegrationHistory>>(
      `${this.api}/history`,
      {
        params: {
          page: page.toString() +1,
          size: size.toString(),
          search
        }
      }
    );

  }

}
