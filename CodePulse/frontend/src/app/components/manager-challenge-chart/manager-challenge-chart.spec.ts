import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ManagerChallengeChartComponent } from './manager-challenge-chart';

describe('ManagerChallengeChartComponent', () => {
  let component: ManagerChallengeChartComponent;
  let fixture: ComponentFixture<ManagerChallengeChartComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ManagerChallengeChartComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(ManagerChallengeChartComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
