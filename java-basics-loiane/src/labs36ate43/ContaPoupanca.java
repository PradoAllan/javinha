package labs36ate43;

public class ContaPoupanca extends ContaBancaria {
    private int diaRendimento;

    public ContaPoupanca() {}

    public ContaPoupanca(String nome) {
        super(nome);
        this.setDiaRendimento(13);
    }

    public void calcularNovoSaldo(double taxaRendimento) {
        if (taxaRendimento > 0) {
            this.setSaldo(this.getSaldo() + (this.getSaldo() * taxaRendimento));
            return ;
        }
        System.err.println("Taxa de rendimento inferior a 0.");
    }

    public int getDiaRendimento() {
        return diaRendimento;
    }

    public void setDiaRendimento(int diaRendimento) {
        this.diaRendimento = diaRendimento;
    }

    @Override
    public String toString() {
        return "Conta Poupanca{" + this.getNumConta() + " dono: " + this.getNomeCliente() + " saldo: " + this.getSaldo() + "}";
    }


}
