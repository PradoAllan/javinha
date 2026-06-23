package aula47;

public class Excecao {
    public static void main(String[] args) {

        int[] array = new int[4];
        try {
            System.out.println("Antes da exceção...");

            array[4] = 1; // Código que, ao executado, pode throw alguma exception

            System.out.println("Não será executado...");
        } catch (Exception e) {
            System.out.println("Não pode acessar este índice..."); // só executa se o escopo do try throw alguma exception
            System.exit(0); // Faz o programa encerrar. Dessa forma, o FINALLY não é executado.
        } finally {
            for (int i = 1; i < array.length; i++) { // Código que SEMPRE executa. Independente do que aconteca
                array[i] = 42;
            }
        }

        for (int number : array) {
            System.out.println(number);
        }
    }
}
