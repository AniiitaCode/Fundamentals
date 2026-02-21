package Fundamentals.Fundamentals_2;

import java.util.Scanner;

public class RefactoringPrimeChecker {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int number = Integer.parseInt(scanner.nextLine());

        for (int i = 2; i <= number; i++) {

            boolean isCurrentNumber = true;

            for (int j = 2; j < i; j++) {

                if (i % j == 0) {

                    isCurrentNumber = false;

                    break;

                }

            }

            System.out.printf("%d -> %b%n", i, isCurrentNumber);

        }

    }
}
