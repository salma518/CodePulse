import { Component, Input } from '@angular/core';
import {CommonModule} from '@angular/common';

@Component({
  selector: 'app-manager-stat-card',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './manager-stat-card.html',
  styleUrls: ['./manager-stat-card.css']
})
export class ManagerStatCardComponent {

  @Input() icon: string = '';

  @Input() title: string = '';

  @Input() value: number | string = '';

  @Input() color: string = 'blue';

}
