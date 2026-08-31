import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ManagerDashboardPageComponent } from './manager-dashboard-page';

describe('ManagerDashboardPageComponent', () => {
  let component: ManagerDashboardPageComponent;
  let fixture: ComponentFixture<ManagerDashboardPageComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ManagerDashboardPageComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(ManagerDashboardPageComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
