package aula12;

import java.util.Scanner;

public class LeituraDadosTeclado {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Type your name: ");
        String name = scan.nextLine();

        System.out.println("Hi: " + name);

    }
}
