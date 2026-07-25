import { Component } from '@angular/core';
import { MatDialogModule } from '@angular/material/dialog';
import { MatLabel } from '@angular/material/form-field';
import { MatFormField } from '@angular/material/form-field';

@Component({
  selector: 'app-todo-new-dialog',
  imports: [MatDialogModule, MatLabel, MatFormField],
  templateUrl: './todo-new-dialog.html',
  styleUrl: './todo-new-dialog.scss',
})
export class TodoNewDialog {}
