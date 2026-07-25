import { Component, signal } from '@angular/core';
import { Todo } from '../todo';
import { TodoItem } from '../todo-item/todo-item';
import { MatButtonModule } from '@angular/material/button';

@Component({
  selector: 'app-todo-grid',
  imports: [TodoItem, MatButtonModule],
  templateUrl: './todo-grid.html',
  styleUrl: './todo-grid.scss',
})
export class TodoGrid {
  protected toDoList = signal<Todo[]>([
    {
      id: 1,
      title: "Estudar",
      isDone: false
    },
    {
      id: 2,
      title: "Ler 30 minutos",
      isDone: true
    },
    {
      id: 3,
      title: "Treinar",
      isDone: false
    },
    {
      id: 4,
      title: "Lavar o carro",
      isDone: true
    },
    {
      id: 5,
      title: "Arrumar a mala para a viagem",
      isDone: false
    }
  ]);

  
}
