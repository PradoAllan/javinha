import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { TodoGrid } from './todo/todo-grid/todo-grid';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, TodoGrid],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
  protected readonly title = signal('todo-list');
}
