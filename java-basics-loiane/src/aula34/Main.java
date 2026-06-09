package aula34;

public class Main {

    public static void main(String[] args) {
        System.out.println("O valor de pi: " + Static.returnPi());

        System.out.println("2 X pi: " + Static.multiplyPerPi(2.0));

        System.out.println("O valor de pi: " + Static.pi);

//        Static.pi = 10; Náo podemos modificar o valor de um atributo final.
        System.out.println("O valor de pi: " + Static.pi);
    }
}
