package Fundamentals.Fundamentals_3;

import java.util.Arrays;
import java.util.Scanner;

public class LadyBugs {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int sizeField = Integer.parseInt(scanner.nextLine());
        int[] field = new int[sizeField];

        int[] ladyBugsIndexes = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        for (int ladyBugIndex : ladyBugsIndexes) {
            if (ladyBugIndex >= 0 && ladyBugIndex <= sizeField - 1) {
                field[ladyBugIndex] = 1;
            }
        }

        String command = scanner.nextLine();
        while (!command.contains("end")) {
            String[] commandData = command.split(" ");
            int ladybugIndex = Integer.parseInt(commandData[0]);
            String commandRightAndLeft = commandData[1];
            int directionIndex = Integer.parseInt(commandData[2]);

            if (ladybugIndex >= 0 && ladybugIndex <= field.length - 1 && field[ladybugIndex] == 1) {
                field[ladybugIndex] = 0;
            }
            if (commandRightAndLeft.contains("right")) {
                ladybugIndex += directionIndex;

                if (ladybugIndex <= field.length - 1 && field[ladybugIndex] == 1) {
                    ladybugIndex += directionIndex;
                }
                if (ladybugIndex <= field.length - 1) {
                    field[ladybugIndex] = 1;
                }
            } else if (commandRightAndLeft.contains("left")) {
                ladybugIndex -= directionIndex;

                if (ladybugIndex >= 0 && field[ladybugIndex] == 1) {
                    ladybugIndex -= directionIndex;
                }
                if (ladybugIndex >= 0) {
                    field[ladybugIndex] = 1;
                }
            }


            command = scanner.nextLine();

        }
        for (int number : field) {
            System.out.print(number + " ");
        }


    }
}
