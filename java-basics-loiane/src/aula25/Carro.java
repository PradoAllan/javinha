package aula25;

public class Carro {
    String marca;
    String modelo;
    int potencia;
    int capacidadeCombustivel;
    double consumoCombustivel;

    void exibirAutonomia() {
        System.out.println("O carro " + modelo + " faz " + consumoCombustivel * capacidadeCombustivel + "km/l");
    }

    double calcularAutonomia() {
        return (consumoCombustivel * capacidadeCombustivel);
    }
}
