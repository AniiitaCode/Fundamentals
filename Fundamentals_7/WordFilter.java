package Fundamentals.Fundamentals_7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class WordFilter {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<String> words = Arrays.stream(scanner.nextLine().split(" "))
                .collect(Collectors.toList());

        List<String> newWords = new ArrayList<>();
        for (String word : words) {
            if (word.length() % 2 == 0) {
                newWords.add(word);
            }
        }

        for (String word : newWords) {
            // System.out.println(word);


            words.stream().filter(e -> word.length() % 2 == 0);
            System.out.println(word);
        }


    }
}
