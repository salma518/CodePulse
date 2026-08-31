import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ResponsableHeaderComponent } from './responsable-header';

describe('ResponsableHeaderComponent', () => {
  let component: ResponsableHeaderComponent;
  let fixture: ComponentFixture<ResponsableHeaderComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ResponsableHeaderComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(ResponsableHeaderComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
