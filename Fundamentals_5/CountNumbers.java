package Fundamentals.Fundamentals_5;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class CountNumbers {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        Collections.sort(numbers);

        int currentNumber = 0;
        int nextNumber = 0;
        int count = 1;
        for (int i = 0; i < numbers.size(); i++) {
            currentNumber = numbers.get(i);

            if (i + 1 >= 0 && i + 1 < numbers.size()) {
                nextNumber = i + 1;

                if (currentNumber == numbers.get(nextNumber)) {
                    count++;
                } else {
                    System.out.printf("%d -> %d%n", currentNumber, count);
                    count = 1;
                }
            } else {
                System.out.printf("%d -> %d", currentNumber, count);
            }

        }


    }
}
