package Fundamentals.Fundamentals_8;

import java.util.Scanner;

public class TextFilter {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String[] words = scanner.nextLine().split(", ");
        String text = scanner.nextLine();


        for (String symbol : words) {
            String symbolOfStars = convertWordToStars(symbol);
            text = text.replace(symbol, symbolOfStars);
        }
        System.out.println(text);
    }


    private static String convertWordToStars(String symbol) {
        String wordOfStars = "";
        for (int i = 0; i < symbol.length(); i++) {
            wordOfStars += "*";
        }
        return wordOfStars;
    }
}
