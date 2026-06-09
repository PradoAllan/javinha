package aula34;

public class Static {

    static final double pi = 3.1415;
//    private double pi = 3.1415;

    static double returnPi() {
        return (pi);
    }

    static double multiplyPerPi(double value) {
        return (pi * value);
    }
}
