import { Component, input, model, output } from '@angular/core';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIcon } from '@angular/material/icon';


@Component({
  selector: 'app-todo-item',
  imports: [MatCheckboxModule, MatCardModule, MatButtonModule, MatIcon],
  templateUrl: './todo-item.html',
  styleUrl: './todo-item.scss',
})
export class TodoItem {
  readonly title = input.required<string>();
  readonly id = input.required<number>();
  readonly isChecked = model.required<boolean>();
  readonly removeToDoItem = output<number>()

  protected changeCheckState() {
    this.isChecked.set(!this.isChecked())
  }

  protected onRemoveToDoItem() {
    console.log(this.id());
    this.removeToDoItem.emit(this.id());
  }
}
