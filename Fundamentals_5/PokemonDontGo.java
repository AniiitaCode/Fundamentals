package Fundamentals.Fundamentals_5;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class PokemonDontGo {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());


        int sum = 0;
        while (!numbers.isEmpty()) {
            int index = Integer.parseInt(scanner.nextLine());

            if (index < 0) {
                int currentIndex = numbers.get(0);
                sum += currentIndex;
                numbers.set(0, numbers.get(numbers.size() - 1));
                for (int j = 0; j <= numbers.size() - 1; j++) {
                    if (numbers.get(j) <= currentIndex) {
                        numbers.set(j, numbers.get(j) + currentIndex);
                    } else {
                        numbers.set(j, numbers.get(j) - currentIndex);
                    }
                }
            } else if (index >= 0 && index <= numbers.size() - 1) {
                int currentIndex = numbers.get(index);
                sum += currentIndex;
                numbers.remove(index);
                for (int k = 0; k <= numbers.size() - 1; k++) {
                    if (numbers.get(k) <= currentIndex) {
                        numbers.set(k, numbers.get(k) + currentIndex);
                    } else {
                        numbers.set(k, numbers.get(k) - currentIndex);
                    }
                }
            } else {
                int currentIndex = numbers.get(numbers.size() - 1);
                sum += currentIndex;
                numbers.set(numbers.size() - 1, numbers.get(0));
                for (int k = 0; k <= numbers.size() - 1; k++) {
                    if (numbers.get(k) <= currentIndex) {
                        numbers.set(k, numbers.get(k) + currentIndex);
                    } else {
                        numbers.set(k, numbers.get(k) - currentIndex);
                    }
                }
            }
        }
        System.out.println(sum);


    }
}
