import {ChangeDetectorRef, Component, HostListener, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';

import { NotificationService } from '../../services/notification.service';
import { Notification } from '../../models/notification';
import {Router, RouterLink} from '@angular/router';

@Component({
  selector: 'app-notification-dropdown',
  standalone: true,
  imports: [CommonModule,RouterLink],
  templateUrl: './notification-dropdown.html',
  styleUrls: ['./notification-dropdown.css']
})
export class NotificationDropdownComponent implements OnInit {

  notifications: Notification[] = [];

  unread = 0;

  opened = false;

  loading = false;

  constructor(
    private notificationService: NotificationService,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {

    this.loadNotifications();

  }

  loadNotifications(): void {

    this.loading = true;

    this.notificationService
      .getMyNotifications(0, 5)
      .subscribe({

        next: data => {

          this.notifications =
            data.content;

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

    this.notificationService.refreshUnreadCount();

    this.notificationService.unreadCount$
      .subscribe(count => {

        this.unread = count;

      });

  }

  toggleDropdown() {

    this.opened = !this.opened;

  }

  markAsRead(notification: Notification) {

    if (!notification.id) return;

    this.notificationService
      .markAsRead(notification.id)
      .subscribe(() => {

        notification.statut = "ENVOYE";

        this.notificationService.refreshUnreadCount();


      });

  }

  markAllAsRead() {

    this.notificationService
      .markAllAsRead()
      .subscribe(() => {

        this.notifications.forEach(n => n.statut = "ENVOYE" );
        this.unread = 0;
        this.notificationService.refreshUnreadCount();
        this.loadNotifications();


      });

  }

  @HostListener('document:click')
  closeDropdown() {

    this.opened = false;

  }

  stopPropagation(event: MouseEvent) {

    event.stopPropagation();

  }

  openNotification(notification: Notification){

    if(notification.statut === 'EN_ATTENTE'){

      this.notificationService

        .markAsRead(notification.id)

        .subscribe(() => {
          this.notificationService.refreshUnreadCount();
          this.loadNotifications();
        });

    }

    this.router.navigate([
      '/feedback',
      notification.challengeId
    ]);

  }

}
