package aula29;

public class Carro {

    private String marca; // Atributo privado
    String modelo; // Atributo publico
    private int potencia;
    private int capacidadeCombustivel;
    private double consumoCombustivel;

    Carro(String marca, String modelo, int potencia, int capacidadeCombustivel, double consumoCombustivel) {
        this.marca = marca;
        this.modelo = modelo;
        this.potencia = potencia;
        this.capacidadeCombustivel = capacidadeCombustivel;
        this.consumoCombustivel = consumoCombustivel;
        System.out.println("O construtor da classe Carro foi chamado...");
    }

    void exibirCarro() {
        System.out.println("Carro " + this.marca + " " + this.modelo + " com a potencia de " + this.potencia + "cv");
    }
}
