package Fundamentals.Fundamentals_4;

import java.text.DecimalFormat;
import java.util.Scanner;

public class MathPower {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double number = Double.parseDouble(scanner.nextLine());
        int power = Integer.parseInt(scanner.nextLine());

        getMathPower(number, power);
        System.out.println(new DecimalFormat("0.####").format(getMathPower(number, power)));


    }

    public static double getMathPower(double number, int power) {

        return Math.pow(number, power);
    }
}
