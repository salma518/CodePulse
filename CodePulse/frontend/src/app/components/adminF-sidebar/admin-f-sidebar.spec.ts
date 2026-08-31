import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AdminFSidebarComponent } from './admin-f-sidebar';

describe('AdminFSidebarComponent', () => {
  let component: AdminFSidebarComponent;
  let fixture: ComponentFixture<AdminFSidebarComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminFSidebarComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(AdminFSidebarComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
