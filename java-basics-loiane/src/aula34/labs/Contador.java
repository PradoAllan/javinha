package aula34.labs;

public class Contador {
    private static int contador = 0;

    Contador() {
        this.incrementarContador();
    }

    private void incrementarContador() {
        contador++;
    }

    private void decrementarContador() {
        contador--;
    }

    private void zerarContador() {
        contador = 0;
    }

    public int retornarContador() {
        return (contador);
    }
}
