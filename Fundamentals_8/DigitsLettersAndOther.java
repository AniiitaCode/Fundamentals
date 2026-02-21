package Fundamentals.Fundamentals_8;

import java.util.Scanner;

public class DigitsLettersAndOther {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        String text = scanner.nextLine();

        StringBuilder allDigit = new StringBuilder();
        StringBuilder allLetters = new StringBuilder();
        StringBuilder allOthers = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {

            if (Character.isDigit(text.charAt(i))) {
                allDigit.append(text.charAt(i));
            } else if (Character.isLetter(text.charAt(i))) {
                allLetters.append(text.charAt(i));
            } else {
                allOthers.append(text.charAt(i));
            }

        }

        System.out.println(allDigit);
        System.out.println(allLetters);
        System.out.println(allOthers);


    }
}
