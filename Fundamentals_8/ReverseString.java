package Fundamentals.Fundamentals_8;

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String command = scanner.nextLine();

        //String reversedWord = "";
        String newWord = "";
        String word = "";
        while (!command.equals("end")) {
            word = command;

            String reversedWord = reverseWord(word);


            System.out.printf("%s = %s%n", word, reversedWord);

            command = scanner.nextLine();
        }
    }

    private static String reverseWord(String word) {
        char[] reversedResult = new char[word.length()];
        int reversedResultInd = 0;
        for (int i = word.length() - 1; i >= 0; i--) {
            char currentChar = word.charAt(i);
            reversedResult[reversedResultInd] = currentChar;
            reversedResultInd += 1;
        }
        return new String(reversedResult);
    }


}
