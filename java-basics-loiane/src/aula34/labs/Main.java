package aula34.labs;

public class Main {

    public static void main(String[] args) {
        System.out.println("===== Contador =====");
        Contador counter = new Contador();

       System.out.println(counter.retornarContador());

        Contador counter2 = new Contador();

        System.out.println(counter.retornarContador());
        System.out.println(counter2.retornarContador());

        System.out.println("===== Calculadora =====");
        System.out.println(Calculadora.somar(10, 42));
        System.out.println(Calculadora.subtrair(42, 10));
        System.out.println(Calculadora.multiplicar(10, 4.2));
        System.out.println(Calculadora.dividir(42, 10));
        System.out.println(Calculadora.elevar(2, 4));
    }
}
