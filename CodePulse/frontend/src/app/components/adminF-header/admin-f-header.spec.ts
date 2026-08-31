import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AdminFHeaderComponent } from './admin-f-header';

describe('AdminFHeaderComponent', () => {
  let component: AdminFHeaderComponent;
  let fixture: ComponentFixture<AdminFHeaderComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminFHeaderComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(AdminFHeaderComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
