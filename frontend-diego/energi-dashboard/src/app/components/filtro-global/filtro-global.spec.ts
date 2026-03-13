import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FiltroGlobal } from './filtro-global';

describe('FiltroGlobal', () => {
  let component: FiltroGlobal;
  let fixture: ComponentFixture<FiltroGlobal>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [FiltroGlobal],
    }).compileComponents();

    fixture = TestBed.createComponent(FiltroGlobal);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
