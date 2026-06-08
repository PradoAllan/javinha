package aula25;

import Aula24.labs.Conta;
import javax.sql.rowset.CachedRowSet;

public class Main {

    public static void main(String[] args) {
        Carro car = new Carro();

        car.marca = "Porsche";
        car.modelo = "911 Turbo s";
        car.potencia = 650;
        car.capacidadeCombustivel = 62;
        car.consumoCombustivel = 0.5;

        car.exibirAutonomia();

        System.out.println("O carro faz: " + car.calcularAutonomia() + "km/l");
    }
}
