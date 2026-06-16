package labs36ate43;

public class Ex1 {
    public static void main(String[] args) {
        ContaBancaria[] contas = new ContaBancaria[3];

        contas[0] = new ContaPoupanca("Allan");
        contas[1] = new ContaBancaria("Prado");
        contas[2] = new ContaEspecial("Silva");

        contas[0].depositar(4200);
        contas[1].depositar(800);
        contas[2].depositar(2500);

        for (ContaBancaria conta : contas) {
            conta.sacar(2100);
        }

        for (ContaBancaria conta : contas) {
            System.out.println(conta.toString());
        }

        ContaPoupanca poupanca = new ContaPoupanca("Teste");
        poupanca.depositar(50000);
        poupanca.calcularNovoSaldo(0.5);
        System.out.println(poupanca.getSaldo());

    }
}
