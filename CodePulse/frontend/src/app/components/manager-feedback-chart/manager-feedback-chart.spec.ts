import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ManagerFeedbackChartComponent } from './manager-feedback-chart';

describe('ManagerFeedbackChartComponent', () => {
  let component: ManagerFeedbackChartComponent;
  let fixture: ComponentFixture<ManagerFeedbackChartComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ManagerFeedbackChartComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(ManagerFeedbackChartComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
