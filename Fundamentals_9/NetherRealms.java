package Fundamentals.Fundamentals_9;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class NetherRealms {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        List<String> demonNames = Arrays.stream(scanner.nextLine().split("\\s*,\\s*"))
                .collect(Collectors.toList());


        for (int i = 0; i < demonNames.size(); i++) {

            String demonName = demonNames.get(i);
            int health = 0;
            double damage = 0.00;
            for (char symbol : demonName.toCharArray()) {

                if (Character.isLetter(symbol)) {
                    health += symbol;
                }
            }

            Pattern pattern = Pattern.compile("-?\\d+\\.?\\d*");
            Matcher matcher = pattern.matcher(demonName);


            while (matcher.find()) {
                double currentMatcher = Double.parseDouble(matcher.group());
                damage += currentMatcher;
            }

            for (char symbol : demonName.toCharArray()) {
                if (symbol == '*') {
                    damage *= 2;
                } else if (symbol == '/') {
                    damage /= 2;
                }
            }

            System.out.printf("%s - %d health, %.2f damage%n", demonName, health, damage);

        }


    }
}
