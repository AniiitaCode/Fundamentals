package Fundamentals.Fundamentals_2;

import java.util.Scanner;

public class PrintPartOfTheASCIIITable {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int startIndex = Integer.parseInt(scanner.nextLine());
        int endIndex = Integer.parseInt(scanner.nextLine());

        for (int i = startIndex; i <= endIndex; i++) {
            System.out.printf((char) i + " ");
        }


    }
}
