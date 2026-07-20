import { Component, signal, computed } from '@angular/core';
import { ProductCard } from '../product-card/product-card';
import { Products } from '../products';
import { MatIcon } from "@angular/material/icon";
import { MatInputModule } from '@angular/material/input';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-product-grid',
  imports: [ProductCard, MatIcon, MatInputModule, FormsModule],
  templateUrl: './product-grid.html',
  styleUrl: './product-grid.scss',
})
export class ProductGrid {
  protected products = signal<Products[]>([
    {
      id: 1,
      name: "Keyboard",
      description: "Logitech mx keys keyboard",
      price: 150
    },
    {
      id: 2,
      name: "Mouse",
      description: "Logitech mx mouse",
      price: 180,
      originalPrice: 200
    },
    {
      id: 3,
      name: "Wireless headphone bose qc35",
      description: "Premium wireless headphone.",
      price: 850,
      originalPrice: 1000
    }
  ]);

  protected readonly searchTerm = signal('');

  protected filteredProducts = computed(() => {
    const term = this.searchTerm().toLocaleLowerCase().trim();

    if (!term) return this.products();
    return (this.products().filter((products) =>
      products.name.toLocaleLowerCase().includes(term) ||
      products.description.toLocaleLowerCase().includes(term)
    ));
  });

  protected onAddToCart(product: Products) {
    console.log("product got clicked.", product.name);
  }

}
