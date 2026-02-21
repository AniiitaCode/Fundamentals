package Fundamentals.Fundamentals_9;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StarEnigma {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        String regex = "[starSTAR]";
        String messageRegex = "^[^@\\-!:>]*@(?<planet>[A-Za-z]+)[^@\\-!:>]*:(?<population>[\\d]+)[^@\\-!:>]*!(?<attack>[AD])![^@\\-!:>]*->(?<count>\\d+)[^@\\-!:>]*$";

        Pattern pattern = Pattern.compile(messageRegex);
        List<String> attacked = new ArrayList<>();
        List<String> destroyed = new ArrayList<>();


        for (int i = 1; i <= n; i++) {
            String message = scanner.nextLine();
            int counter = 0;

            Pattern patternKey = Pattern.compile(regex);
            Matcher matcher = patternKey.matcher(message);

            while (matcher.find()) {
                counter++;
            }

            StringBuilder sb = new StringBuilder(message);
            for (int j = 0; j < sb.length(); j++) {
                int newChar = sb.charAt(j) - counter;
                sb.setCharAt(j, (char) newChar);
            }

            Matcher messageMatcher = pattern.matcher(sb.toString());
            while (messageMatcher.find()) {
                String planetName = messageMatcher.group("planet");
                String population = messageMatcher.group("population");
                String attackType = messageMatcher.group("attack");
                String count = messageMatcher.group("count");

                if (attackType.equals("A")) {
                    attacked.add(planetName);
                } else if (attackType.equals("D")) {
                    destroyed.add(planetName);
                }
            }
        }
        System.out.printf("Attacked planets: %d%n", attacked.size());

        attacked.stream().sorted(String::compareTo)
                .forEach(p -> System.out.printf("-> %s%n", p));

        System.out.printf("Destroyed planets: %d%n", destroyed.size());

        destroyed.stream().sorted(String::compareTo)
                .forEach(p -> System.out.printf("-> %s%n", p));


    }
}
