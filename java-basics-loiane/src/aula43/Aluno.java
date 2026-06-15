package aula43;

import java.util.Arrays;

public class Aluno {
    private String nome;
    private double[] notas;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNotas(double[] notas) {
        this.notas = notas;
    }

//    @Override
//    public String toString() {
//        String s = this.nome + "\n";
//        for (double nota : this.notas) {
//            s += nota + " ";
//        }
//        return s;
//    }


    @Override
    public String toString() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                ", notas=" + Arrays.toString(notas) +
                '}';
    }
}
