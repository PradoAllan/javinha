import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TodoNewDialog } from './todo-new-dialog';

describe('TodoNewDialog', () => {
  let component: TodoNewDialog;
  let fixture: ComponentFixture<TodoNewDialog>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TodoNewDialog],
    }).compileComponents();

    fixture = TestBed.createComponent(TodoNewDialog);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
