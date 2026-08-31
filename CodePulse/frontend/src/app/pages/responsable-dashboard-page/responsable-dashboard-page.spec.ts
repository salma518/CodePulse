import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ResponsableDashboardPageComponent } from './responsable-dashboard-page';

describe('ResponsableDashboardPageComponent', () => {
  let component: ResponsableDashboardPageComponent;
  let fixture: ComponentFixture<ResponsableDashboardPageComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ResponsableDashboardPageComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(ResponsableDashboardPageComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
