import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ResponsableQuestionHistoryComponent } from './responsable-question-history';

describe('ResponsableQuestionHistoryComponent', () => {
  let component: ResponsableQuestionHistoryComponent;
  let fixture: ComponentFixture<ResponsableQuestionHistoryComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ResponsableQuestionHistoryComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(ResponsableQuestionHistoryComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
