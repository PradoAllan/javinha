package aula55;

public class Calcular {
    public static void main(String[] args) {
        for (Calculadora aux: Calculadora.values()) {
            System.out.println("Operadores: " + aux + " -> " + aux.getOperador());
        }

        System.out.println("método toString()");

        for (Calculadora aux: Calculadora.values()) {
            System.out.println(aux.toString());
        }

        System.out.println("Métodos abstratos implementados.");

        System.out.println("-> " + Enum.valueOf(Calculadora.class, "ADICAO").calcular(21, 21));
        System.out.println("-> " + Enum.valueOf(Calculadora.class, "SUBTRACAO").calcular(42, 21));
        System.out.println("-> " + Enum.valueOf(Calculadora.class, "DIVISAO").calcular(10, 2));
        System.out.println("-> " + Enum.valueOf(Calculadora.class, "MULTIPLICACAO").calcular(21, 21));

        try {
            System.out.println("-> " + Enum.valueOf(Calculadora.class, "OUTRO").calcular(21, 21));
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("USANDO METODOS ABSTRATOS PELO FOR....");

        for (Calculadora aux: Calculadora.values()) {
//            System.out.println("-> " + Enum.valueOf(Calculadora.class, aux.toString()).calcular(4, 2));
            System.out.println(aux.calcular(4, 2));
        }

    }
}
