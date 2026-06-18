package labs44ate46;

public class Circulo extends Figura2D implements DimensaoSuperficial {
    private double raio;

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Pi.VALUE * (this.getRaio() * this.getRaio());
    }
}
