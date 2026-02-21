package Fundamentals.Fundamentals_7;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class SoftUniExamResults {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        LinkedHashMap<String, Integer> results = new LinkedHashMap<>();
        LinkedHashMap<String, Integer> languages = new LinkedHashMap<>();

        String command = scanner.nextLine();
        while (!command.equals("exam finished")) {
            String[] commandData = command.split("-");
            String username = commandData[0];

            if (commandData.length == 3) {
                String language = commandData[1];
                int points = Integer.parseInt(commandData[2]);


                if (!results.containsKey(username)) {
                    results.put(username, points);
                } else {
                    int currentPoints = results.get(username);
                    if (points > currentPoints) {
                        results.put(username, points);
                    }
                }

                if (!languages.containsKey(language)) {
                    languages.put(language, 1);
                } else {
                    languages.put(language, languages.get(language) + 1);
                }

            } else {
                results.remove(username);
            }


            command = scanner.nextLine();
        }

        System.out.println("Results:");
        for (Map.Entry<String, Integer> entry : results.entrySet()) {
            System.out.printf("%s | %s%n", entry.getKey(), entry.getValue());
        }

        System.out.println("Submissions:");
        for (Map.Entry<String, Integer> entry : languages.entrySet()) {
            System.out.printf("%s - %d%n", entry.getKey(), entry.getValue());
        }


    }
}
