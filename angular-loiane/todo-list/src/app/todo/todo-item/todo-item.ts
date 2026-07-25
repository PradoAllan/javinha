import { Component, input, model } from '@angular/core';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { MatCardModule } from '@angular/material/card';

@Component({
  selector: 'app-todo-item',
  imports: [MatCheckboxModule, MatCardModule],
  templateUrl: './todo-item.html',
  styleUrl: './todo-item.scss',
})
export class TodoItem {
  readonly title = input.required<string>();
  readonly isChecked = model.required<boolean>();

  protected changeCheckState() {
    this.isChecked.set(!this.isChecked())
  }
}
