package aula35;

public class Recursividade {

    static int fatorialRecursivo(int n) {
        if (n == 0)
            return (1);
        return (n * fatorialRecursivo(n - 1));
    }

    public static void main(String[] args) {
        System.out.println(fatorialRecursivo(5));
    }
}
