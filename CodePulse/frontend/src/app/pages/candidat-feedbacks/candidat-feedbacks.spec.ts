import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CandidatFeedbacksComponent } from './candidat-feedbacks';

describe('CandidatFeedbacksComponent', () => {
  let component: CandidatFeedbacksComponent;
  let fixture: ComponentFixture<CandidatFeedbacksComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CandidatFeedbacksComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(CandidatFeedbacksComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
