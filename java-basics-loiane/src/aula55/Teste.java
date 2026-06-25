package aula55;

public class Teste {
    public static void main(String[] args) {
        DiasSemana[] dias = DiasSemana.values();

        for (int i = 0; i < dias.length; i++) {
            System.out.println(dias[i] + " - " + dias[i].getValue());
        }

        for (DiasSemana dia: dias) {
            System.out.println(dia + " = " + dia.getValue());
        }

        for (DiasSemana dia: DiasSemana.values()) {
            System.out.println("->" + dia + " - " + dia.getValue());
        }

        System.out.println();

        System.out.println(Enum.valueOf(DiasSemana.class, "SABADO"));

        DiasSemana aux = Enum.valueOf(DiasSemana.class, "DOMINGO");

        System.out.println(aux);

    }
}
