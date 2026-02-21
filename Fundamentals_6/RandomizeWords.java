package Fundamentals.Fundamentals_6;

import java.util.*;
import java.util.stream.Collectors;

public class RandomizeWords {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<String> words = Arrays.stream(scanner.nextLine().split(" "))
                .collect(Collectors.toList());
        List<String> newWords = new ArrayList<>();

        Random random = new Random();

        int wordLength = words.size();
        for (int i = 0; i < wordLength; i++) {
            int index = random.nextInt(words.size());

            newWords.add(words.get(index));
            words.remove(index);

        }
        for (String word : newWords) {
            System.out.println(word);
        }
    }
}

