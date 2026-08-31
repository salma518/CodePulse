import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CandidatProfileComponent } from './candidat-profile';

describe('CandidatProfile', () => {
  let component: CandidatProfileComponent;
  let fixture: ComponentFixture<CandidatProfileComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CandidatProfileComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(CandidatProfileComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
