package Fundamentals.Fundamentals_5;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ListOperations {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        String command = scanner.nextLine();
        while (!command.equals("End")) {
            String[] commandData = command.split(" ");
            String comm = commandData[0];

            if (comm.equals("Add")) {
                int numb = Integer.parseInt(commandData[1]);
                numbers.add(numb);
            }
            if (comm.equals("Insert")) {
                int numb = Integer.parseInt(commandData[1]);
                int index = Integer.parseInt(commandData[2]);
                if (index >= 0 && index <= numbers.size() - 1) {
                    numbers.add(index, numb);
                } else {
                    System.out.println("Invalid index");
                }
            }
            if (comm.equals("Remove")) {
                int index = Integer.parseInt(commandData[1]);
                if (index >= 0 && index <= numbers.size() - 1) {
                    numbers.remove(index);
                } else {
                    System.out.println("Invalid index");
                }
            }
            if (comm.equals("Shift")) {
                String comm1 = commandData[1];
                int count = Integer.parseInt(commandData[2]);
                if (comm1.equals("left")) {
                    for (int i = 0; i < count; i++) {
                        int firstNum = numbers.get(0);
                        numbers.add(firstNum);
                        numbers.remove(0);
                    }
                }
            }
            if (comm.equals("Shift")) {
                String comm1 = commandData[1];
                int count = Integer.parseInt(commandData[2]);
                if (comm1.equals("right")) {
                    for (int i = 0; i < count; i++) {
                        int lastNumb = numbers.get(numbers.size() - 1);
                        numbers.add(0, lastNumb);
                        numbers.remove(numbers.size() - 1);
                    }
                }
            }


            command = scanner.nextLine();
        }

        for (int numb : numbers) {
            System.out.print(numb + " ");
        }


    }
}
