import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ManagerStatCardComponent } from './manager-stat-card';
import {ManagerDashboardPageComponent} from '../../pages/manager-dashboard-page/manager-dashboard-page';

describe('ManagerStatCardComponent', () => {
  let component: ManagerStatCardComponent;
  let fixture: ComponentFixture<ManagerStatCardComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ManagerStatCardComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(ManagerStatCardComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
