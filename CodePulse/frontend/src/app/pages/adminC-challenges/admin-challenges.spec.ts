import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AdminChallengesComponent } from './admin-challenges';
import {AdminSidebarComponent} from '../../components/adminC-sidebar/admin-sidebar';

describe('AdminChallengesComponent', () => {
  let component: AdminChallengesComponent;
  let fixture: ComponentFixture<AdminChallengesComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminChallengesComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(AdminChallengesComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
