package Aula24.labs;

public class Labs {
    public static void main(String[] args) {
        Lampada lampadas = new Lampada();

        lampadas.marca = "Philips";
        lampadas.modelo = "Led";
        lampadas.potencia = 15;
        lampadas.valor = 3.00;
        lampadas.quantidadeEmEstoque = 40;
        lampadas.quantidadeVendida = 0;

        Livro livros = new Livro();

        livros.titulo = "O Apagamento";
        livros.autor = "Eslen Delanogare";
        livros.editora = "novatec";
        livros.ibsn = "nao sei o ibsn";
        livros.generoLiterario = "Romance";
        livros.quantidadePaginas = 342;
        livros.isCapaDura = false;
        livros.valor = 66.90;

        Conta minhaConta = new Conta();

        minhaConta.numero = "4242.3214.6543.00";
        minhaConta.saldo = 42.42;
        minhaConta.limite = 100.00;
        minhaConta.isEspecial = false;

        Contato novo = new Contato();

        novo.nome = "allan";
        novo.sobrenome = "prado";
        novo.idade = 26;
        novo.numeroCelular = "21 99090-9191";

    }
}
