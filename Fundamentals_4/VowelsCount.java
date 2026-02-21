package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class VowelsCount {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();

        getVowelsCount(text);
    }

    public static void getVowelsCount(String text) {
        int count = 0;
        char currentLeter = 0;
        for (int i = 0; i <= text.length() - 1; i++) {
            currentLeter = text.charAt(i);
            if (currentLeter == 'a' || currentLeter == 'i' || currentLeter == 'e' || currentLeter == 'o' || currentLeter == 'u'
                    || currentLeter == 'A' || currentLeter == 'I' || currentLeter == 'E' || currentLeter == 'O' || currentLeter == 'U') {
                count++;
            }
        }
        System.out.println(count);
    }
}
