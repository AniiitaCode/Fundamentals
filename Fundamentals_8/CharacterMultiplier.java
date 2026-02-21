package Fundamentals.Fundamentals_8;

import java.util.Scanner;

public class CharacterMultiplier {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String[] strings = scanner.nextLine().split(" ");
        String firstString = strings[0];
        String secondString = strings[1];

        getCharacterMultiplier(firstString, secondString);
        System.out.println(getCharacterMultiplier(firstString, secondString));

    }

    public static int getCharacterMultiplier(String firstString, String secondString) {
        int maxLength = Math.max(firstString.length(), secondString.length());
        int minLength = Math.min(firstString.length(), secondString.length());

        int sum = 0;
        for (int i = 0; i <= minLength - 1; i++) {
            sum += firstString.charAt(i) * secondString.charAt(i);
        }

        if (firstString.length() == secondString.length()) {
            //System.out.println(sum);
        } else if (maxLength == firstString.length()) {
            for (int i = minLength; i < firstString.length(); i++) {
                sum += firstString.charAt(i);
            }
            //  System.out.println(sum);
        } else if (maxLength == secondString.length()) {
            for (int i = minLength; i < secondString.length(); i++) {
                sum += secondString.charAt(i);
            }

        }
        return sum;
    }
}
