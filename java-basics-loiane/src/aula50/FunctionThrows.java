package aula50;

import java.util.InputMismatchException;
import java.util.Scanner;

public class FunctionThrows {

    public static double leNumero() throws Exception {
        Scanner scan = new Scanner(System.in);
        double num = scan.nextDouble();
        return num;
    }

    public static void main(String[] args) {
        System.out.println("Digite um numero decimal: ");

        try {
            double num = leNumero();
            System.out.println("Você digitou: " + num);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Entrada invalida.");
            e.printStackTrace();
        } catch (InputMismatchException e) {
            System.out.println("Peguei...");
            e.getMessage();
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("generic");
            e.printStackTrace();
        }
    }
}
