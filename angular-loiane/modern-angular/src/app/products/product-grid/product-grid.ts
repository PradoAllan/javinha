import { Component, signal } from '@angular/core';
import { ProductCard } from '../product-card/product-card';
import { Products } from '../products';
import { MatIcon } from "@angular/material/icon";

@Component({
  selector: 'app-product-grid',
  imports: [ProductCard, MatIcon],
  templateUrl: './product-grid.html',
  styleUrl: './product-grid.scss',
})
export class ProductGrid {
  protected products = signal<Products[]>([
    {
      id: 1,
      name: "Keyboard",
      description: "Logitech mx keys keyboard",
      price: 100
    },
    {
      id: 2,
      name: "Keyboard",
      description: "Logitech mx keys keyboard",
      price: 1000,
      originalPrice: 500
    },
    {
      id: 3,
      name: "Keyboard",
      description: "Logitech mx keys keyboard",
      price: 1,
    }
  ]);
}
