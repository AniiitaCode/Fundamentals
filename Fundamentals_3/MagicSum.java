package Fundamentals.Fundamentals_3;

import java.util.Arrays;
import java.util.Scanner;

public class MagicSum {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int[] numbers = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();
        int magicNumber = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < numbers.length - 1; i++) {
            int currentIndex = numbers[i];
           // int afterIndex = numbers[i + 1];
            for (int j = i; j < numbers.length - 1; j++) {
                int afterIndex = numbers[j + 1];


            if (currentIndex + afterIndex == magicNumber) {
                System.out.printf("%d %d%n", currentIndex, afterIndex);
            }
        }
            }

    }
}
