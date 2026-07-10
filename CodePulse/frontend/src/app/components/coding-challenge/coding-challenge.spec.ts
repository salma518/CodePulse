import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CodingChallengeComponent } from './coding-challenge';

describe('CodingChallenge', () => {
  let component: CodingChallengeComponent ;
  let fixture: ComponentFixture<CodingChallengeComponent >;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CodingChallengeComponent ],
    }).compileComponents();

    fixture = TestBed.createComponent(CodingChallengeComponent );
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
