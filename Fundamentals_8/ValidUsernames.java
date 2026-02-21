package Fundamentals.Fundamentals_8;

import java.util.Scanner;

public class ValidUsernames {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String[] strings = scanner.nextLine().split(", ");


        for (String string : strings) {

            boolean length = getNeededLength(string);
            boolean letter = getCharacterIsLetter(string);
            boolean digit = getCharacterIsDigit(string);
            boolean hyphens = getCharacterIsHypHens(string);
            boolean underScores = getCharacterIsUnderScores(string);
            boolean otherSymbols = getCharacterIsOtherSymbols(string);


            if (length && !otherSymbols) {
                if (letter || digit || hyphens || underScores) {
                    System.out.println(string);
                }
            }
        }
    }

    private static boolean getCharacterIsOtherSymbols(String string) {

        for (char symbol : string.toCharArray()) {
            if (symbol >= 32 && symbol <= 44 || symbol >= 46 && symbol <= 47
                    || symbol >= 58 && symbol <= 64 || symbol >= 91 && symbol <= 94 || symbol == 96
                    || symbol >= 123 && symbol <= 126) {
                return true;
            }
        }
        return false;
    }

    private static boolean getCharacterIsUnderScores(String string) {

        for (char symbol : string.toCharArray()) {
            if (symbol == '_') {
                return true;
            }
        }
        return false;
    }

    private static boolean getCharacterIsHypHens(String string) {

        for (char symbol : string.toCharArray()) {
            if (symbol == '-') {
                return true;
            }
        }
        return false;
    }

    private static boolean getCharacterIsDigit(String string) {

        for (char symbol : string.toCharArray()) {
            if (Character.isDigit(symbol)) {
                return true;
            }
        }
        return false;
    }

    private static boolean getCharacterIsLetter(String string) {

        for (char symbol : string.toCharArray()) {
            if (Character.isLetter(symbol)) {
                return true;
            }
        }
        return false;
    }

    private static boolean getNeededLength(String string) {

        if (string.length() >= 3 && string.length() <= 16) {
            return true;
        }
        return false;
    }
}
