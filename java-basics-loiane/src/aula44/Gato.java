package aula44;

public class Gato extends Mamifero{
    private String raca;

    @Override
    public String amamentar() {
        return "";
    }

    @Override
    public String emitirSom() {
        return "";
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }
}
