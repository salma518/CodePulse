import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ResponsableUsersComponent } from './responsable-users';

describe('ResponsableUsersComponent', () => {
  let component: ResponsableUsersComponent;
  let fixture: ComponentFixture<ResponsableUsersComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ResponsableUsersComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(ResponsableUsersComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
