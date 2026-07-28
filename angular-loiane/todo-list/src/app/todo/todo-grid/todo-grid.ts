import { Component, signal, inject, computed } from '@angular/core';
import { Todo } from '../todo';
import { TodoItem } from '../todo-item/todo-item';
import { MatButtonModule } from '@angular/material/button';
import { TodoNewDialog } from '../todo-new-dialog/todo-new-dialog';
import { MatDialog } from '@angular/material/dialog'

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

  readonly title = signal('')
  readonly dialog = inject(MatDialog);

  openDialog(): void {
    const dialogRef = this.dialog.open(TodoNewDialog);

    dialogRef.afterClosed().subscribe(result => {
      console.log('The dialog was closed');
      console.log(this.toDoList())
      if (result !== undefined) {
        this.title.set(result);
      }
      if (result) {
        let id = this.toDoList().length + 1;
        this.toDoList.update(lista => [
          ...lista,
          {
            id: id,
            title: result,
            isDone: false 
          }
        ])
      }
    });
  }

  protected onRemoveToDoItem(title: string){
    console.log(title)
    this.toDoList.update(todo => todo.filter(element => element.title !== title));
  }
  
}
