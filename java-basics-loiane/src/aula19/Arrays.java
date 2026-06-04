package aula19;

public class Arrays {
    public static void main(String[] args) {
        String[] names = new String[10]; // Temos um array de tamanho 10

        for (String name: names) {
            System.out.println(name);
        }

        int[] ages = new int[5];

        for (int age: ages) {
            System.out.println(age);
        }

        boolean[] conditions = new boolean[5];

        for (boolean condition: conditions) {
            System.out.println(condition);
        }

        System.out.println(names.length);
        System.out.println(ages.length);
        System.out.println(conditions.length);
    }
}
