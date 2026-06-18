package labs44ate46;

public class Cubo extends Figura3D implements DimensaoSuperficial, DimensaoVolumetrica {
    public double lado;

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return 6 * (this.getLado() * this.getLado());
    }

    @Override
    public double calcularVolume() {
        return 0;
    }
}
