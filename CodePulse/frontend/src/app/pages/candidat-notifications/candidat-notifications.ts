import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';

import { Notification } from '../../models/notification';
import { NotificationService } from '../../services/notification.service';
import {PaginationComponent} from '../../components/pagination/pagination';

@Component({
  selector: 'app-candidat-notifications',
  standalone: true,
  imports: [
    CommonModule,
    RouterLink,
    PaginationComponent
  ],
  templateUrl: './candidat-notifications.html',
  styleUrls: ['./candidat-notifications.css']
})
export class CandidatNotificationsComponent implements OnInit {

  notifications: Notification[] = [];

  filteredNotifications: Notification[] = [];

  loading = true;

  page = 0;

  size = 5;

  search = '';

  totalPages = 0;

  totalElements = 0;

  filter = 'ALL';

  constructor(
    private notificationService: NotificationService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {

    this.loadNotifications();

  }

  loadNotifications(): void {

    this.loading = true;

    this.notificationService
      .getMyNotifications(
        this.page,
        this.size
      )
      .subscribe({

        next: data => {

          this.notifications =
            data.content;

          this.totalPages =
            data.totalPages;

          this.totalElements =
            data.totalElements;

          this.applyFilter(false);

          this.loading = false;

          this.cdr.detectChanges();

        },

        error: error => {

          console.error(
            'Erreur chargement notifications',
            error
          );

          this.loading = false;

        }

      });

  }

  changePage(page:number){

    this.page = page;

    this.loadNotifications();

    this.cdr.detectChanges();

  }

  changeSize(size: number){
    this.size = size;
    this.page=0;
    this.loadNotifications();
    this.cdr.detectChanges();
  }

  applyFilter(resetPage: boolean = true): void {

    switch(this.filter){

      case 'UNREAD':

        this.filteredNotifications =
          this.notifications.filter(
            n => n.statut === 'EN_ATTENTE'
          );

        break;

      case 'READ':

        this.filteredNotifications =
          this.notifications.filter(
            n => n.statut === 'ENVOYE'
          );

        break;

      default:

        this.filteredNotifications =
          this.notifications;

    }

    if (resetPage) {

      this.page = 0;

    }

  }

  changeFilter(filter:string){

    this.filter = filter;

    this.page =0;

    this.applyFilter();

  }

  markAsRead(notification:Notification){

    if(notification.statut==="ENVOYE") return;

    this.notificationService
      .markAsRead(notification.id)
      .subscribe(()=>{

        notification.statut="ENVOYE";

        this.notificationService.refreshUnreadCount();
        this.loadNotifications();

        this.applyFilter();

      });

  }



}
