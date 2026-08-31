import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ManagerCandidatFeedbacksComponent } from './manager-candidat-feedbacks';

describe('ManagerCandidatFeedbacksComponent', () => {
  let component: ManagerCandidatFeedbacksComponent;
  let fixture: ComponentFixture<ManagerCandidatFeedbacksComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ManagerCandidatFeedbacksComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(ManagerCandidatFeedbacksComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
