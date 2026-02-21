package Fundamentals.Fundamentals_3;

import java.util.Arrays;
import java.util.Scanner;

public class TopInteger {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int[] numbers = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();


        for (int index = 0; index < numbers.length - 1; index++) {
            int currentNumb = numbers[index];

            boolean isBigger = true;

            for (int i = index + 1; i <= numbers.length - 1; i++) {
                int numberAfter = numbers[i];

                if (currentNumb <= numberAfter) {
                    isBigger = false;
                    break;
                }
            }

            if (isBigger) {
                System.out.print(currentNumb + " ");
            }
        }

        System.out.print(numbers[numbers.length - 1]);

    }
}
