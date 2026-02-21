package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class SmallestOfThreeNumbers {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int numb1 = Integer.parseInt(scanner.nextLine());
        int numb2 = Integer.parseInt(scanner.nextLine());
        int numb3 = Integer.parseInt(scanner.nextLine());

        printSmallestNumber(numb1, numb2, numb3);
    }

    public static void printSmallestNumber(int numb1, int numb2, int numb3) {
        int minNumber = Integer.MAX_VALUE;

        if (numb1 < minNumber) {
            minNumber = numb1;
        }
        if (numb2 < minNumber) {
            minNumber = numb2;
        }
        if (numb3 < minNumber) {
            minNumber = numb3;
        }
        System.out.println(minNumber);
    }
}
