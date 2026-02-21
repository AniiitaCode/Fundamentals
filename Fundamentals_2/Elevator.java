package Fundamentals.Fundamentals_2;

import java.util.Scanner;

public class Elevator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int personCount = Integer.parseInt(scanner.nextLine());
        int capacity = Integer.parseInt(scanner.nextLine());

        double result = Math.ceil(personCount * 1.0 / capacity);

        System.out.printf("%.0f", result);


    }
}
