package aula37;

public class Professor extends Pessoa{
    private String departamento;
    private String nomeCurso;
    private double salario;

    public Professor() {}

    public Professor(String nome, String endereco, String cpf, String telefone) {
        super(nome, endereco, telefone, cpf);
    }

    @Override
    public void exibirPessoa() {
        System.out.println("Professor: ");
        super.exibirPessoa();
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getNomeCurso() {
        return nomeCurso;
    }

    public void setNomeCurso(String nomeCurso) {
        this.nomeCurso = nomeCurso;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public double calcularSalarioLiquido() {
        return (1);
    }
}
