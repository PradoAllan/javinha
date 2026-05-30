package aula13.labs;

import java.util.Arrays;
import java.util.Scanner;

public class Labs {
    public static void e01() {
        System.out.println("Hello world!");
    }

    public static void e02() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Type a number: ");
        int number = scan.nextInt();
        System.out.println("The number typed was: " + number);
    }

    public static void e03() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Type two numbers: ");
        int number1 = scan.nextInt();
        int number2 = scan.nextInt();
        int sum = number1 + number2;
        System.out.println("The sum is: " + sum);
    }

    public static void e04() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Type 4 grades: ");
        int[] array = new int[4];
        for (int i = 0; i < 4; i++) {
            array[i] = scan.nextInt();
        }
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        System.out.println("The average: " + sum / array.length);
//        System.out.println(Arrays.stream(array).sum() / array.length);
    }

    public static void e05() {
        double m = 10.0;
        double cm = m * 100;

        System.out.println(m + " metros para cm: " + cm);
    }

    public static void e06(){
        Scanner scan = new Scanner(System.in);

        System.out.println("Type the circles radius: ");
        double r = scan.nextDouble();
        double area = 2 * 3.14 * r;
        System.out.println("The area is: " + area);
    }

    // base * h
    public static void e07() {
        double b = 5.5;
        double h = 3.8;
        double area = b * h;

        System.out.println("The area * 2 is: " + area * 2);
    }

    public static void e08() {
        Scanner scan = new Scanner(System.in);

        System.out.println("How much do you make by hour?");
        double moneyByHour = scan.nextDouble();
        System.out.println("How many hours do work monthly?");
        double hourMonthly = scan.nextDouble();
        System.out.println("You make " + moneyByHour * hourMonthly + " per month!");
    }

    public static void e09() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Type the temperature in Fahrenheit: ");
        double f = scan.nextDouble();
        double fInCelsius = (5 * (f - 32) / 9);
        System.out.println(f + " temperature in Celsius is: " + fInCelsius);
    }

    public static void e10() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Type the temperature in Celsius: ");
        double c = scan.nextDouble();
        double cInFahrenheit = (c * 9 / 5) + 32;
        System.out.println(c + " temperature in Celsius is: " + cInFahrenheit);
    }

    public static void e12() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Type your height: ");
        double h = scan.nextDouble();
        double idealWeight = (72.7 * h) - 58;
        System.out.println("Your ideal weight is: " + idealWeight);
    }

    public static void e13() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Type your height and 'm' for masculine and 'f' for feminine: ");
        double h = scan.nextDouble();
        char gender = scan.next().charAt(0);
        double idealWeight = 0;

        if (gender == 'm') {
            idealWeight = (72.7 * h) - 58;
        } else if (gender == 'f') {
            idealWeight = (62.1 * h) - 44.7;
        }

        System.out.println("Type your weight: ");
        double realWeight = scan.nextDouble();

        if (realWeight > idealWeight) {
            System.out.println("You are overweight.");
        } else if (realWeight < idealWeight) {
            System.out.println("You are underweight.");
        } else
            System.out.println("You are in the correct weight!");
    }

    public static void e14() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Type the fish weight: ");
        double over = scan.nextDouble() - 50;
        double tax = 0;
        if (over > 0)
            tax = over * 4.00;
        else
            over = 0;
        System.out.println("Weight: " + over + " tax: " + tax);
    }

    public static void main(String[] args) {
        e01();
        e02();
        e03();
        e04();
        e05();
        e06();
        e07();
        e08();
        e09();
        e10();
        e12();
        e13();
        e14();
    }
}
