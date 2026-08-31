import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AdminFeedbackDashboardComponent } from './admin-feedback';

describe('AdminFeedbackDashboardComponent', () => {
  let component: AdminFeedbackDashboardComponent;
  let fixture: ComponentFixture<AdminFeedbackDashboardComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminFeedbackDashboardComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(AdminFeedbackDashboardComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
