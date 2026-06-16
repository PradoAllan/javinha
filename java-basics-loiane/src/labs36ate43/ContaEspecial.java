package labs36ate43;

public class ContaEspecial extends ContaBancaria {
    private double limite;

    public ContaEspecial() {}

    public ContaEspecial(String nome) {
        super(nome);
        this.setLimite(2000);
    }

    @Override
    public void sacar(double valor) {
        if (this.getSaldo() < valor) {
            // aqui daria pra jogar uma exception
            System.err.println("Saldo insuficiente.");
            return;
        }
        if (valor <= 0) {
            System.err.println("Valor incorreto.");
            return;
        }
        if (valor > this.limite) {
            System.err.println("Erro ao sacar. Limite excedido.");
        }
        System.out.println("Saldo anterior: " + this.getSaldo());
        this.setSaldo(this.getSaldo() - valor);
        System.out.println("Saldo atual: " + this.getSaldo());
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    @Override
    public String toString() {
        return "Conta Especial{" + this.getNumConta() + " dono: " + this.getNomeCliente() + " saldo: " + this.getSaldo() + "}";
    }
}
