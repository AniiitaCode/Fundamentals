package Fundamentals.Fundamentals_8;

import java.util.Scanner;

public class LettersChangeNumbers {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String[] passwords = scanner.nextLine().split("\\s+");

        double totalSum = 0.00;
        for (String password : passwords) {
            double currentSum = getCurrentSum(password);
            totalSum += currentSum;
        }

        System.out.printf("%.2f", totalSum);


    }

    private static double getCurrentSum(String password) {

        double sum = 0.00;
        char firstLetter = password.charAt(0);
        char secondLetter = password.charAt(password.length() - 1);
        double number = Double.parseDouble(password.replace(firstLetter, ' ').replace(secondLetter, ' ').trim());


        if (Character.isUpperCase(firstLetter)) {
            int positionFirstLetter = (int) firstLetter - 64;
            number = number / positionFirstLetter;

        } else {
            int positionLowerLetter = (int) firstLetter - 96;
            number = number * positionLowerLetter;
        }

        if (Character.isUpperCase(secondLetter)) {
            int positionUpperLetter = (int) secondLetter - 64;
            number = number - positionUpperLetter;

        } else {
            int positionLowerLetter = (int) secondLetter - 96;
            number = number + positionLowerLetter;
        }
        sum += number;
        return sum;
    }
}
