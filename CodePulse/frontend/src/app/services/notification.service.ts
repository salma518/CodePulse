import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import {BehaviorSubject, Observable} from 'rxjs';
import { Notification } from '../models/notification';
import {Page} from '../models/Page';

@Injectable({
  providedIn: 'root'
})
export class NotificationService {

  private api =
    "http://localhost:8080/api/notifications";

  constructor(private http: HttpClient) {}

  private unreadCount = new BehaviorSubject<number>(0);

  unreadCount$ = this.unreadCount.asObservable();

  refreshUnreadCount(){

    this.getUnreadCount().subscribe(count=>{

      this.unreadCount.next(count);

    });

  }

  getMyNotifications(
    page: number,
    size: number
  ): Observable<Page<Notification>> {

    return this.http.get<Page<Notification>>(
      `${this.api}/my`,
      {
        params: {
          page: page+1,
          size
        }
      }
    );

  }

  getUnreadCount(): Observable<number> {

    return this.http.get<number>(
      `${this.api}/count`
    );

  }

  markAsRead(id:number){

    return this.http.put(
      `${this.api}/${id}/read`,
      {}
    );

  }

  markAllAsRead(){

    return this.http.put(
      `${this.api}/read-all`,
      {}
    );

  }

}
