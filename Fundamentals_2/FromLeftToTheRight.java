package Fundamentals.Fundamentals_2;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class FromLeftToTheRight {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());

        long maxNumber = 0;
        long lastDigit = 0;
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            List<Long> numbers = Arrays.stream(scanner.nextLine().split(" "))
                    .map(Long::parseLong)
                    .collect(Collectors.toList());

            long firstNumber = numbers.get(0);
            long secondNumber = numbers.get(1);

            maxNumber = Math.max(firstNumber, secondNumber);

            while (maxNumber != 0) {
                lastDigit = Math.abs(maxNumber % 10);
                sum += lastDigit;
                maxNumber /= 10;
            }

            System.out.printf("%d%n", sum);
            sum = 0;

        }


    }
}
