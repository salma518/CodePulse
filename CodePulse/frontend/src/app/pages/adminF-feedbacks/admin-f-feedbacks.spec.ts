import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AdminFFeedbacksComponent } from './admin-f-feedbacks';
import {AdminFIntegrationComponent} from '../adminF-integration/admin-f-integration';

describe('AdminFFeedbacksComponent', () => {
  let component: AdminFFeedbacksComponent;
  let fixture: ComponentFixture<AdminFFeedbacksComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminFFeedbacksComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(AdminFFeedbacksComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
