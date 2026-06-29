package aula61;

import java.util.Locale;

public class Main {
    public static Carro changeAtributes(Carro car) {
        car = new Carro("teste", "teste", 10);
//        car.setMarca("teste");
//        car.setModelo("teste");
//        car.setPotencia(0);
        System.out.println(car);
        return car;
    }

    public static void changeString(String name) {
        name = name.toUpperCase();
    }

    public static void changeAge(int age) {
        age = 42;
    }

    public static void main(String[] args) {
        Carro car = new Carro("911", "Porsche", 650);
        System.out.println(car.toString());
        Carro aux = changeAtributes(car);
        System.out.println(aux.toString());
        System.out.println(car + " " + aux);

        String name = "allan";
        System.out.println(name);
        changeString(name);
        System.out.println(name);

        int age = 26;
        System.out.println(age);
        changeAge(age);
        System.out.println(age);
    }
}
