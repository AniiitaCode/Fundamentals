package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class SignOfInteger {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int numb = Integer.parseInt(scanner.nextLine());

        printNumber(numb);


    }


    public static void printNumber(int numb) {
        if (numb > 0) {
            System.out.printf("The number %d is positive.", numb);
        }
        if (numb < 0) {
            System.out.printf("The number %d is negative.", numb);
        }
        if (numb == 0) {
            System.out.printf("The number %d is zero.", numb);
        }
    }
}
