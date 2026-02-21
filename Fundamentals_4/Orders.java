package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class Orders {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String order = scanner.nextLine();
        int quantity = Integer.parseInt(scanner.nextLine());

        printTotalPrice(order, quantity);


    }

    public static void printTotalPrice(String order, int quantity) {

        if (order.equals("coffee")) {
            double totalPrice = quantity * 1.50;
            System.out.printf("%.2f", totalPrice);
        }
        if (order.equals("water")) {
            double totalPrice = quantity * 1.00;
            System.out.printf("%.2f", totalPrice);
        }
        if (order.equals("coke")) {
            double totalPrice = quantity * 1.40;
            System.out.printf("%.2f", totalPrice);
        }
        if (order.equals("snacks")) {
            double totalPrice = quantity * 2.00;
            System.out.printf("%.2f", totalPrice);
        }

    }
}
