package labs44ate46;

public class Triangulo extends Figura2D implements DimensaoSuperficial {
    private double base;
    private double altura;

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (this.getAltura() * this.getBase()) / 2;
    }
}
