import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ManagerSidebarComponent } from './manager-sidebar';

describe('ManagerSidebarComponent', () => {
  let component: ManagerSidebarComponent;
  let fixture: ComponentFixture<ManagerSidebarComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ManagerSidebarComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(ManagerSidebarComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
