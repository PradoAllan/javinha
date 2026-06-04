package aula16;

public class WhileDoWhile {
    public static void main(String[] args) {
        int i = 0;

        while (i <= 10) {
            System.out.println("Value of  i: " + i);
            i++;
        }
        System.out.println("Value of i before do while loop: " + i);
        do {
            System.out.println("Hello i: " + i);
            i++;
        } while (i <= 10);

        String[] names = {"allan", "luis", "jose"};

        for (int j = 0; j < names.length; j++) {
            System.out.println("Name: " + names[j]);
        }

        for (String name: names) {
            System.out.println("Name: " + name);
        }

    }
}
