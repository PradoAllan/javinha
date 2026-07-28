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
  readonly isChecked = model.required<boolean>();
  readonly removeToDoItem = output<string>()

  protected changeCheckState() {
    this.isChecked.set(!this.isChecked())
  }

  protected onRemoveToDoItem() {
    console.log(this.title());
    this.removeToDoItem.emit(this.title());
  }
}
