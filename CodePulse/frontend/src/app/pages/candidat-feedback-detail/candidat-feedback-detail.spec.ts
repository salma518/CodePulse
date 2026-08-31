import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CandidatFeedbackDetailComponent } from './candidat-feedback-detail';

describe('CandidatFeedbackDetailComponent', () => {
  let component: CandidatFeedbackDetailComponent;
  let fixture: ComponentFixture<CandidatFeedbackDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CandidatFeedbackDetailComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(CandidatFeedbackDetailComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
