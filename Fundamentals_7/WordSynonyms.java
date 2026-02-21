package Fundamentals.Fundamentals_7;

import java.util.*;

public class WordSynonyms {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int count = Integer.parseInt(scanner.nextLine());

        LinkedHashMap<String, String> words = new LinkedHashMap<>();

        for (int i = 1; i <= count; i++) {
            String word = scanner.nextLine();
            String synonyms = scanner.nextLine();


            if (!words.containsKey(word)) {
                List<String> synonymsList = new ArrayList<>();
                synonymsList.add(synonyms);
                words.put(word, String.valueOf(synonymsList));
            } else {
                List<String> synonymsList = new ArrayList<>(Collections.singletonList(words.get(word)));
                synonymsList.add(synonyms);
                words.put(word, String.valueOf(synonymsList));
            }
        }


        for (Map.Entry<String, String> entry : words.entrySet()) {
            String currentWord = entry.getKey();
            List<String> currentSynonyms = Collections.singletonList(entry.getValue());
            System.out.printf("%s - %s%n", currentWord, String.join(", ", currentSynonyms)
                    .replace("[", "")
                    .replace("]", ""));
        }


    }
}
