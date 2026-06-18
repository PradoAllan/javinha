package labs44ate46;

public class Cilindro extends Figura3D implements DimensaoSuperficial, DimensaoVolumetrica {
    private double raio;
    private double altura;

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return ((2 * Pi.VALUE) * this.getRaio()) * (this.getRaio() + this.getAltura());
    }

    @Override
    public double calcularVolume() {
        return 0;
    }
}
