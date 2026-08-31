import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AdminFIntegrationComponent } from './admin-f-integration';

describe('AdminFIntegrationComponent', () => {
  let component: AdminFIntegrationComponent;
  let fixture: ComponentFixture<AdminFIntegrationComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminFIntegrationComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(AdminFIntegrationComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
