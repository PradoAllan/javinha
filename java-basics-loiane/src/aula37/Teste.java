package aula37;

public class Teste {

    public static void main(String[] args) {
        Aluno aluno = new Aluno("Allan", "Centro", "12345678910", "99999-9999");
        Professor prof = new Professor("Loiane", "EUA", "09876543210", "98888-8888");

        aluno.exibirPessoa();
        aluno.exibirPessoa("Olá ");
        prof.exibirPessoa();
    }
}
