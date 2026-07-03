package aula66;

import aula61.Carro;

public class GarbageCollector {

    public static void getMemmory() {
        final int MB = 1024 * 1024;

        Runtime runtime = Runtime.getRuntime();

        System.out.println((runtime.totalMemory() - runtime.freeMemory()) / MB);
    }

    public static void main(String[] args) {
        Carro[] cars = new Carro[10000000];

        getMemmory();

        System.out.println("Memoria alocada");

        getMemmory();

        for (int i = 0; i < cars.length; i++) {
            cars[i] = new Carro("Porsche 911", "911 Turbo S", 650);
        }

        getMemmory();

        System.out.println("Memória manipulada");

        getMemmory();

        System.out.println("Memória perdida");

        cars = null;

        getMemmory();

        System.out.println("Memória liberada");

//        Runtime.getRuntime().runFinalization();

        Runtime.getRuntime().gc();

        getMemmory();

    }
}
