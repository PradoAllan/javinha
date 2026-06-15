package aula43;

public class Main {

    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        double[] notas = {1, 2, 4, 10};

        aluno.setNome("Allan");
        aluno.setNotas(notas);
        System.out.println(aluno);

        String s1 = "allan";
        String s2 = "ALlan";

        // Fazer comparação entre objetos usando '=='
        // Não funciona. Pois ele compara os endereços de memória
        // Dos objetos.
        // O correto é usar o .equals()

        System.out.println(s1.equalsIgnoreCase(s2));
    }
}
