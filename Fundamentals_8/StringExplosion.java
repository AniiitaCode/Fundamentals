package Fundamentals.Fundamentals_8;

import java.util.Scanner;

public class StringExplosion {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        StringBuilder textBuilder = new StringBuilder(text);

        int totalAttack = 0;
        for (int i = 0; i <= textBuilder.length() - 1; i++) {
            char currentSymbol = textBuilder.charAt(i);

            if (currentSymbol == '>') {
                int attack = Integer.parseInt(textBuilder.charAt(i + 1) + "");
                totalAttack += attack;

            } else if (currentSymbol != '>' && totalAttack > 0) {
                textBuilder.deleteCharAt(i);
                totalAttack--;
                i--;
            }
        }
        System.out.println(textBuilder);


    }
}
