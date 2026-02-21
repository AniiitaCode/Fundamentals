package Fundamentals.Fundamentals_3;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayModifier {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int[] numbers = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        String command = scanner.nextLine();
        while (!command.equals("end")) {
            String[] commandData = command.split(" ");
            String comm = commandData[0];

            if (comm.contains("swap")) {
                int index1 = Integer.parseInt(commandData[1]);
                int index2 = Integer.parseInt(commandData[2]);

                int firstIndexNumber = numbers[index1];
                int secondIndexNumber = numbers[index2];

                numbers[index1] = secondIndexNumber;
                numbers[index2] = firstIndexNumber;
            }
            if (comm.contains("multiply")) {
                int index1 = Integer.parseInt(commandData[1]);
                int index2 = Integer.parseInt(commandData[2]);

                int firstIndexNumber = numbers[index1];
                int secondIndexNumber = numbers[index2];

                numbers[index1] = firstIndexNumber * secondIndexNumber;
            }
            if (comm.contains("decrease")) {

                for (int i = 0; i <= numbers.length - 1; i++) {
                    numbers[i] -= 1;
                }
            }

            command = scanner.nextLine();
        }
        System.out.println(Arrays.toString(numbers)
                .replace("[", "")
                .replace("]", ""));


    }
}
