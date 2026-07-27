import { Component, inject, model } from '@angular/core';
import { MatDialogModule } from '@angular/material/dialog';
import { MatInputModule } from '@angular/material/input';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatButtonModule } from '@angular/material/button';
import { MatDialogRef,
  MAT_DIALOG_DATA
 } from '@angular/material/dialog';
 import { FormsModule } from '@angular/forms';

 export interface ToDoDialogData {
  title: string
 }

@Component({
  selector: 'app-todo-new-dialog',
  // imports: [MatDialogModule, MatLabel, MatFormField, FormsModule],
  imports: [MatDialogModule, MatFormFieldModule, MatInputModule, MatButtonModule, FormsModule],
  templateUrl: './todo-new-dialog.html',
  styleUrl: './todo-new-dialog.scss',
})
export class TodoNewDialog {
  readonly dialogRef = inject(MatDialogRef<TodoNewDialog>);
  readonly data = inject<ToDoDialogData>(MAT_DIALOG_DATA);
  readonly toDo = model(this.data?.title ?? '');

  onNoClick(): void {
    this.dialogRef.close();
  }
}
