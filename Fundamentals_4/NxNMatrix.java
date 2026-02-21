package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class NxNMatrix {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());

        printNMatrix(n);


    }

    public static void printNMatrix(int n) {
        for (int range = 0; range < n; range++) {
            for (int i = 0; i < n; i++) {

                System.out.print(n + " ");
            }
            System.out.println();
        }
    }
}
