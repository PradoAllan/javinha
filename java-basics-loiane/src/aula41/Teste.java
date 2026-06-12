package aula41;

public class Teste {

    public static void main(String[] args) {
        // Animal cat = new Animal(); // Não pode ser feito.
        Animal cat1 = new Cat();
        Cat cat2 = new Cat();

        cat1.falar();
        cat2.falar();
    }
}
