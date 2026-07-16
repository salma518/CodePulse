import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AdminFeedbackDashboard } from './admin-feedback-dashboard';

describe('AdminFeedbackDashboard', () => {
  let component: AdminFeedbackDashboard;
  let fixture: ComponentFixture<AdminFeedbackDashboard>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminFeedbackDashboard],
    }).compileComponents();

    fixture = TestBed.createComponent(AdminFeedbackDashboard);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
