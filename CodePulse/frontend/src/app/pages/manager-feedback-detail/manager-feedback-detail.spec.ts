import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ManagerFeedbackDetail } from './manager-feedback-detail';

describe('ManagerFeedbackDetail', () => {
  let component: ManagerFeedbackDetail;
  let fixture: ComponentFixture<ManagerFeedbackDetail>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ManagerFeedbackDetail],
    }).compileComponents();

    fixture = TestBed.createComponent(ManagerFeedbackDetail);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
