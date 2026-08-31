import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ManagerFeedbackTableComponent } from './manager-feedback-table';

describe('ManagerFeedbackTableComponent', () => {
  let component: ManagerFeedbackTableComponent;
  let fixture: ComponentFixture<ManagerFeedbackTableComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ManagerFeedbackTableComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(ManagerFeedbackTableComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
