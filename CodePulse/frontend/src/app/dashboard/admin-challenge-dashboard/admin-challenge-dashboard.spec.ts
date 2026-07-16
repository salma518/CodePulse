import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AdminChallengeDashboard } from './admin-challenge-dashboard';

describe('AdminChallengeDashboard', () => {
  let component: AdminChallengeDashboard;
  let fixture: ComponentFixture<AdminChallengeDashboard>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminChallengeDashboard],
    }).compileComponents();

    fixture = TestBed.createComponent(AdminChallengeDashboard);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
