package aula61;

public class Carro {
    private String modelo;
    private String marca;
    private int potencia;

    public Carro(String modelo, String marca, int potencia) {
        this.modelo = modelo;
        this.marca = marca;
        this.potencia = potencia;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

//    @Override
//    public String toString() {
//        return "Carro{" +
//                "modelo='" + modelo + '\'' +
//                ", marca='" + marca + '\'' +
//                ", potencia=" + potencia +
//                '}';
//    }
}
