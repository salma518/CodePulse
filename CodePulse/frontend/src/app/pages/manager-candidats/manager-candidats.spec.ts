import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ManagerCandidatsComponent } from './manager-candidats';

describe('ManagerCandidatsComponent', () => {
  let component: ManagerCandidatsComponent;
  let fixture: ComponentFixture<ManagerCandidatsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ManagerCandidatsComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(ManagerCandidatsComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
