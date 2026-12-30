import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ApiStudents } from './api-students';

describe('ApiStudents', () => {
  let component: ApiStudents;
  let fixture: ComponentFixture<ApiStudents>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ApiStudents],
    }).compileComponents();

    fixture = TestBed.createComponent(ApiStudents);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
