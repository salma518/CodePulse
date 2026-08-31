import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AdminFStatCardComponent } from './admin-f-stat-card';

describe('AdminFStatCardComponent', () => {
  let component: AdminFStatCardComponent;
  let fixture: ComponentFixture<AdminFStatCardComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminFStatCardComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(AdminFStatCardComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
