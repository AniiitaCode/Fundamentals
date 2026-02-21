package Fundamentals.Fundamentals_5;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import java.util.stream.Collectors;

public class CardsGame {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Integer> firstDesk = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        List<Integer> secondDesk = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        int sum = 0;
        int secondLength = secondDesk.size();
        while (!firstDesk.isEmpty() && !secondDesk.isEmpty()) {

            if (firstDesk.get(0) > secondDesk.get(0)) {
                firstDesk.add(firstDesk.get(0));
                firstDesk.remove(0);
                firstDesk.add(secondDesk.get(0));
                secondDesk.remove(0);
            } else if (secondDesk.get(0) > firstDesk.get(0)) {
                secondDesk.add(secondDesk.get(0));
                secondDesk.remove(0);
                secondDesk.add(firstDesk.get(0));
                firstDesk.remove(0);
            } else if (Objects.equals(firstDesk.get(0), secondDesk.get(0))) {
                firstDesk.remove(firstDesk.get(0));
                secondDesk.remove(secondDesk.get(0));
            }
        }

        String topPlayer = "";
        if (firstDesk.size() > secondLength) {
            for (int i = 0; i <= firstDesk.size() - 1; i++) {
                sum += firstDesk.get(i);
                topPlayer = "First player";
            }
        } else {
            for (int i = 0; i <= secondDesk.size() - 1; i++) {
                sum += secondDesk.get(i);
                topPlayer = "Second player";
            }
        }


        System.out.printf("%s wins! Sum: %d", topPlayer, sum);


    }
}
