import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ResponsableDashboardComponent } from './responsable-dashboard';

describe('ResponsableDashboardComponent', () => {
  let component: ResponsableDashboardComponent;
  let fixture: ComponentFixture<ResponsableDashboardComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ResponsableDashboardComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(ResponsableDashboardComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
