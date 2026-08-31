import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ResponsableSidebarComponent } from './responsable-sidebar';

describe('ResponsableSidebarComponent', () => {
  let component: ResponsableSidebarComponent;
  let fixture: ComponentFixture<ResponsableSidebarComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ResponsableSidebarComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(ResponsableSidebarComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
