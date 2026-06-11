package aula37;

public class Aluno extends Pessoa {
    private String[] cursos;
    private double[] notas;

    public Aluno() {
        super();
    }

//    @Override
//    public void exibirPessoa() {
//        System.out.println("O nome do aluno é: " + this.getNome());
//        System.out.println("O endereco do aluno é: " + this.getEndereco());
//        System.out.println("O telefone do aluno é: " + this.getTelefone());
//        System.out.println("O cpf do aluno é: " + this.getCpf());
//    }

    public void exibirPessoa(String frase) {
        System.out.println(frase + this.getNome());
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
