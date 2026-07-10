import { Component, computed, signal } from '@angular/core';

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

  protected counter = signal(0);

  protected double = computed(() => this.counter() * 2 )
  // O computed signal funciona como uma célula com fórmula no Excel.
  // Isto é, caso a fórmula seja =A1*B1.
  // Sempre que alguma das células que tem esse vínculo/interesse mudar
  // o valor da soma (célula com a fórmula) vai alterar automáticamente!
  

  protected increaseCounter() : void {
    this.counter.update(value => value + 1);
  }

  protected decreaseCounter() : void {
    this.counter.update(value => value - 1);
  }

  protected resetCounter() : void {
    this.counter.set(0);
  }

}
