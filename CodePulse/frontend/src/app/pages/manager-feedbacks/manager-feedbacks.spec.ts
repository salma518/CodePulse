import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ManagerFeedbacksComponent } from './manager-feedbacks';

describe('ManagerFeedbacks', () => {
  let component: ManagerFeedbacksComponent ;
  let fixture: ComponentFixture<ManagerFeedbacksComponent >;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ManagerFeedbacksComponent ],
    }).compileComponents();

    fixture = TestBed.createComponent(ManagerFeedbacksComponent );
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
