package aula37;

public class Aluno extends Pessoa {
    private String[] cursos;
    private double[] notas;

    public Aluno() {
        super();
    }

    public Aluno(String nome, String endereco, String cpf, String telefone) {
        super(nome, endereco, telefone, cpf);
    }

    public String[] getCursos() {
        return cursos;
    }

    public void setCursos(String[] cursos) {
        this.cursos = cursos;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNotas(double[] notas) {
        this.notas = notas;
    }

    public double calcularMedia() {
        double media = 0;
        for (double nota: this.notas) {
            media += nota;
        }
        return (media / this.notas.length);
    }

    public boolean verificarAprovado() {
        return true;
    }
}
