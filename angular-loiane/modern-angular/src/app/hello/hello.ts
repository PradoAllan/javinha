import { Component } from '@angular/core';

@Component({
  selector: 'app-hello',
  imports: [],
  templateUrl: './hello.html',
  styleUrl: './hello.scss',
})
export class Hello {
  protected title: string = "Aprado";

  protected disable: boolean = false;

  protected onClick() {
    console.log("Button has been clicked...");

    this.disable = !this.disable;
  }

  protected atualizarTitle(event: Event) {
    const value = (event.target as HTMLInputElement).value;

    this.title = value.toUpperCase();
  }
}
