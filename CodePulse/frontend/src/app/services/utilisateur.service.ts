import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { Utilisateur } from '../models/utilisateur';
import {Page} from '../models/Page';

@Injectable({
  providedIn: 'root'
})
export class UtilisateurService {

  private api = 'http://localhost:8080/api/utilisateurs';

  constructor(private http: HttpClient) {}

  getAll(

    page:number,

    size:number,

    search:string,

    role:string

  ):Observable<Page<Utilisateur>>{

    let params:any={

      page: page +1,

      size

    };

    if(search){

      params.search=search;

    }

    if(role && role!="ALL"){

      params.role=role;

    }

    return this.http.get<Page<Utilisateur>>(

      this.api,

      {params}

    );

  }

  getById(id: number): Observable<Utilisateur> {
    return this.http.get<Utilisateur>(`${this.api}/${id}`);
  }


  getCandidats(

    page:number,

    size:number,

    search:string

  ):Observable<Page<Utilisateur>>{

    return this.http.get<Page<Utilisateur>>(
      `${this.api}/candidats`,
      {
        params:{
          page : page+1,
          size,
          search
        }
      }
    );

  }

  getCurrentUser():Observable<Utilisateur>{

    return this.http.get<Utilisateur>(`${this.api}/me`);

  }


}
