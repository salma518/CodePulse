import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ResponsableStatCard } from './responsable-stat-card';

describe('ResponsableStatCard', () => {
  let component: ResponsableStatCard;
  let fixture: ComponentFixture<ResponsableStatCard>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ResponsableStatCard],
    }).compileComponents();

    fixture = TestBed.createComponent(ResponsableStatCard);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
