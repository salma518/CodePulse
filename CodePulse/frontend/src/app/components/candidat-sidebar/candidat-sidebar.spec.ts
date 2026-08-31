import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CandidatSidebarComponent } from './candidat-sidebar';

describe('CandidatSidebarComponent', () => {
  let component: CandidatSidebarComponent;
  let fixture: ComponentFixture<CandidatSidebarComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CandidatSidebarComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(CandidatSidebarComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
