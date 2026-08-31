import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AdminFQuestionsComponent } from './admin-f-questions';

describe('AdminFQuestionsComponent', () => {
  let component: AdminFQuestionsComponent;
  let fixture: ComponentFixture<AdminFQuestionsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminFQuestionsComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(AdminFQuestionsComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
