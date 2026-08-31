import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AdminFDashboardComponent } from './admin-f-dashboard';
import {AdminUsersComponent} from '../adminC-users/admin-users';

describe('AdminFDashboardComponent', () => {
  let component: AdminFDashboardComponent;
  let fixture: ComponentFixture<AdminFDashboardComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminFDashboardComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(AdminFDashboardComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
