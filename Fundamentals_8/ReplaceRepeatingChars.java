package Fundamentals.Fundamentals_8;

import java.util.Scanner;

public class ReplaceRepeatingChars {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();


        StringBuilder result = new StringBuilder();
        for (int i = 1; i < text.length(); i++) {
            char lastSymbol = text.charAt(i - 1);
            char nextSymbol = text.charAt(i);

            if (lastSymbol == nextSymbol) {
                text.replace(nextSymbol, ' ');
            } else {
                result.append(nextSymbol);
            }
        }
        System.out.print(text.charAt(0));
        System.out.println(result);


    }
}
