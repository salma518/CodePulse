import { Component, HostListener, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';

import { NotificationDropdownComponent } from '../notification-dropdown/notification-dropdown';
import { NotificationService } from '../../services/notification.service';

@Component({
  selector: 'app-admin-header',
  standalone: true,
  imports: [
    CommonModule,
    RouterLink
  ],
  templateUrl: './admin-header.html',
  styleUrls: ['./admin-header.css']
})
export class AdminHeaderComponent implements OnInit {

  prenom = '';

  nom = '';

  today = new Date();

  notificationCount = 0;

  showNotifications = false;

  showMenu = false;

  constructor(

    private notificationService: NotificationService,

    private router: Router

  ){}

  ngOnInit(): void {

    const user = localStorage.getItem("user");

    if(user){

      const u = JSON.parse(user);

      this.prenom = u.prenom;

      this.nom = u.nom;

    }

    this.notificationService.refreshUnreadCount();

    this.notificationService.unreadCount$

      .subscribe(count=>{

        this.notificationCount = count;

      });

  }

  toggleNotifications(){

    this.showNotifications = !this.showNotifications;

    this.showMenu = false;

  }

  toggleMenu(){

    this.showMenu = !this.showMenu;

    this.showNotifications = false;

  }

  logout(){

    localStorage.clear();

    this.router.navigate(['/login']);

  }

  @HostListener('document:click')

  closeMenus(){

    this.showMenu = false;

    this.showNotifications = false;

  }

  stopPropagation(event:MouseEvent){

    event.stopPropagation();

  }

}
