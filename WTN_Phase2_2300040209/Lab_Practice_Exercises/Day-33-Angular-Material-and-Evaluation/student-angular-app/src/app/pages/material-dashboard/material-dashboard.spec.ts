import { ComponentFixture, TestBed } from '@angular/core/testing';
import { MaterialDashboard } from './material-dashboard';

describe('MaterialDashboard', () => {
  let component: MaterialDashboard;
  let fixture: ComponentFixture<MaterialDashboard>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MaterialDashboard],
    }).compileComponents();

    fixture = TestBed.createComponent(MaterialDashboard);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
