import { Component, input, output } from '@angular/core';
import { MatButton } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { Products } from '../products';

@Component({
  selector: 'app-product-card',
  imports: [MatCardModule, MatButton],
  templateUrl: './product-card.html',
  styleUrl: './product-card.scss',
})
export class ProductCard {
  readonly products = input.required<Products>();

  readonly addToCart = output<Products>();

  protected onAddToCart() {
    this.addToCart.emit(this.products());
  }

}
