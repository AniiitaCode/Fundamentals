package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class FactorialDivision {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double number1 = Double.parseDouble(scanner.nextLine());
        double number2 = Double.parseDouble(scanner.nextLine());

        getFactorialNumber1(number1);
        getFactorialNumber2(number2);
        printDivideFactorialNumber1AndFactorialNumber2(getFactorialNumber1(number1), getFactorialNumber2(number2));


    }

    public static double getFactorialNumber1(double number1) {
        double sumFactorial1 = 1.00;
        for (int i = 1; i <= number1; i++) {
            sumFactorial1 *= i;
        }

        return (double) sumFactorial1;
    }

    public static double getFactorialNumber2(double number2) {
        double sumFactorial2 = 1.00;
        for (int i = 1; i <= number2; i++) {
            sumFactorial2 *= i;
        }
        return (double) sumFactorial2;
    }

    public static void printDivideFactorialNumber1AndFactorialNumber2(double getFactorialNumber1, double getFactorialNumber2) {

        System.out.printf("%.2f", getFactorialNumber1 * 1.0 / getFactorialNumber2);
    }
}
