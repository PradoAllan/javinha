package tests;

public class Main {
    public static void main(String[] args) {
        String[] names = new String[3];
        Car[] cars = new Car[3];

        cars[0] = new Car("Porsche", 650);
        cars[1] = new Car("Volks", 300);
        cars[2] = new Car("Mercedez", 580);

        names[0] = "allan";
        names[1] = "prado";
        names[2] = "silva";

        for (Car car: cars) {
            car.setPower(1);
        }

        for (Car car: cars) {
            System.out.println(car.toString());
        }
//        for (int i = 0; i < names.length; i++) {
//            // Acessando o elemento no indice i
//        }
        for (String name: names) {
            name.toUpperCase();
        }

        for (String name: names) {
            System.out.println(name);
        }
    }
}
