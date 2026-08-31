import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NotificationDropdownComponent } from '../notification-dropdown/notification-dropdown';
import {NotificationService} from '../../services/notification.service';
import {count} from 'rxjs';
import { HostListener} from '@angular/core';
import {RouterLink, RouterLinkActive} from '@angular/router';

@Component({
  selector: 'app-candidat-header',
  standalone: true,
  imports: [
    CommonModule,
    NotificationDropdownComponent,
    RouterLink,
    RouterLinkActive
  ],
  templateUrl: './candidat-header.html',
  styleUrls: ['./candidat-header.css']
})
export class CandidatHeaderComponent implements OnInit {

  prenom = '';
  nom = '';

  today = new Date();

  showNotifications = false;

  notificationCount = 0;

  constructor(

    private notificationService: NotificationService

  ){}

  ngOnInit(): void {

    const user = localStorage.getItem('user');

    if (user) {

      const u = JSON.parse(user);

      this.prenom = u.prenom ?? '';

      this.nom = u.nom ?? '';

    }
    this.notificationService.refreshUnreadCount();

    this.notificationService.unreadCount$
      .subscribe(count=>{
        this.notificationCount = count;
      });

  }

  toggleNotifications(): void {

    this.showNotifications = !this.showNotifications;

  }

  @HostListener('document:click')
  closeDropdown(){

    this.showNotifications = false;

  }
  stopPropagation(event:MouseEvent){

    event.stopPropagation();

  }

}
