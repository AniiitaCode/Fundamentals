package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class MultiplyEvensByOdds {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int number = Integer.parseInt(scanner.nextLine());

        getMultiplyEvenSum(number);
        getMultiplyOddSum(number);
        System.out.println(Math.abs(getMultiplyEvenSum(number) * getMultiplyOddSum(number)));

    }

    public static int getMultiplyEvenSum(int number) {
        int lastDigit = 0;
        int evenSum = 0;
        while (number != 0) {
            lastDigit = number % 10;
            if (lastDigit % 2 == 0) {
                evenSum += lastDigit;
            }
            number /= 10;

        }
        return evenSum;

    }

    public static int getMultiplyOddSum(int number) {
        int lastDigit = 0;
        int oddSum = 0;
        while (number != 0) {
            lastDigit = number % 10;
            if (lastDigit % 2 != 0) {
                oddSum += lastDigit;
            }
            number /= 10;
        }
        return oddSum;
    }
}
