package aula67;

public class Main {

    public static void main(String[] args) {
        Integer num = 42;

        Threads aux = new Threads(1, 100, num);
        Threads aux2 = new Threads(2, 200, num);

        for (long i = 0; i < 2000000000; i++) {

        }

        System.out.println("Teste" + num);
    }
}
