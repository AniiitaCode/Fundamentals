package Fundamentals.Fundamentals_2;

import java.util.Scanner;

public class PoundsToDollars {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double pound = Double.parseDouble(scanner.nextLine());
        double dollars = 1.36;

        double poundsToDollars = pound * dollars;


        System.out.printf("%.3f", poundsToDollars);


    }
}
