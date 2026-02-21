package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class PasswordValidator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String password = scanner.nextLine();

        validLengthPassword(password);
        isConsistOnlyLeterAndDigits(password);
        hasAtLeast2Digits(password);

        if (validLengthPassword(password) && isConsistOnlyLeterAndDigits(password) && hasAtLeast2Digits(password)) {
            System.out.println("Password is valid");
        }
        if (!validLengthPassword(password)) {
            System.out.println("Password must be between 6 and 10 characters");
        }
        if (!isConsistOnlyLeterAndDigits(password)) {
            System.out.println("Password must consist only of letters and digits");
        }
        if (!hasAtLeast2Digits(password)) {
            System.out.println("Password must have at least 2 digits");
        }


    }

    public static boolean validLengthPassword(String password) {
        return password.length() >= 6 && password.length() <= 10;
    }

    public static boolean isConsistOnlyLeterAndDigits(String password) {
        for (int i = 0; i < password.length(); i++) {
            char symbol = password.toLowerCase().charAt(i);
            if ((symbol < 48 || symbol > 57) && (symbol < 97 || symbol > 122)) {
                return false;
            }
        }
        return true;
    }

    public static boolean hasAtLeast2Digits(String password) {
        int counter = 0;
        for (int i = 0; i < password.length(); i++) {
            char symbol = password.charAt(i);
            if (symbol >= 48 && symbol <= 57) {
                counter++;
            }
        }
        return counter >= 2;
    }
}






