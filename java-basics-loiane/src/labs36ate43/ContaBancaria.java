package labs36ate43;

public class ContaBancaria {
    private String nomeCliente;
    private static int counter = 0;
    private int numConta;
    private double saldo = 0;

    public ContaBancaria() {}

    public ContaBancaria(String nomeCliente) {
        this.nomeCliente = nomeCliente;
        this.numConta = counter + 1;
        counter++;
    }

    public void sacar(double valor) {
        if (this.saldo < valor) {
            // aqui daria pra jogar uma exception
            System.err.println("Saldo insuficiente.");
            return;
        }
        if (valor <= 0) {
            System.err.println("Valor incorreto.");
            return;
        }
        this.saldo -= valor;
        System.out.println("Valor sacado: " + valor + "\nNovo saldo: " + this.saldo);
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.err.println("Valor incorreto.");
            return;
        }
        System.out.println("Saldo atual: " + this.saldo);
        this.saldo += valor;
        System.out.println("Novo saldo: " + this.saldo);
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public int getNumConta() {
        return numConta;
    }

//    public void setNumConta(String numConta) {
//        this.numConta = numConta;
//    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return "Conta Bancaria{" + this.getNumConta() + " dono: " + this.getNomeCliente() + " saldo: " + this.getSaldo() + "}";
    }
}
