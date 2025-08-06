import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TradeBoard } from './trade-board';

describe('TradeBoard', () => {
  let component: TradeBoard;
  let fixture: ComponentFixture<TradeBoard>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TradeBoard]
    })
    .compileComponents();

    fixture = TestBed.createComponent(TradeBoard);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
