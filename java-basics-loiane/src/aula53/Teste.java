package aula53;

public class Teste {

    public static void main(String[] args) {
        imprimeConstantes(DiaSemanaConstantes.SEGUNDA);
        imprimeConstantes(DiaSemanaConstantes.QUINTA);
        imprimeConstantes(42); // Gera um possível BUG silencioso, pois pode aceitar qualquer int.

        imprimeEnum(DiaSemana.SEGUNDA);
        imprimeEnum(DiaSemana.DOMINGO);
//        imprimeEnum(42); // Aqui gera um erro de compilação. Realizando o Type-safety.
    }

    public static void imprimeConstantes(int dia) {
        switch (dia) {
            case 1:
                System.out.println("Segunda-feira");
                break;
            case 2:
                System.out.println("Terça-feira");
                break;
            case 3:
                System.out.println("Quarta-feira");
                break;
            case 4:
                System.out.println("Quinta-feira");
                break;
            case 5:
                System.out.println("Sexta-feira");
                break;
            case 6:
                System.out.println("Sábado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
        }
    }

    public static void imprimeEnum(DiaSemana dia) {
        switch (dia) {
            case SEGUNDA -> System.out.println("Segunda-feira");
            case TERCA -> System.out.println("Terça-feira");
            case QUARTA -> System.out.println("Quarta-feira");
            case QUINTA -> System.out.println("Quinta-feira");
            case SEXTA -> System.out.println("Sexta-feira");
            case SABADO -> System.out.println("Sábado");
            case DOMINGO -> System.out.println("Domingo");
        }
    }
}
