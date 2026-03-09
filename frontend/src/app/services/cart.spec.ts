import { TestBed } from '@angular/core/testing';
import { CartComponent } from '../pages/cart/cart';

describe('Cart', () => {
  let service: CartComponent;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(CartComponent);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
