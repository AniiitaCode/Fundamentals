package Fundamentals.Fundamentals_5;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ChangeList {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        String command = scanner.nextLine();
        while (!command.equals("end")) {
            String[] commandData = command.split(" ");
            String comm = commandData[0];

            if (comm.equals("Delete")) {
                int numb = Integer.parseInt(commandData[1]);
                for (int i = 0; i < numbers.size(); i++) {

                    if (numbers.get(i) == numb) {
                        numbers.remove(numbers.get(i));
                    }
                }
            }
            if (comm.equals("Insert")) {
                int element = Integer.parseInt(commandData[1]);
                int position = Integer.parseInt(commandData[2]);

                numbers.add(position, element);

            }

            command = scanner.nextLine();
        }

        for (int num : numbers) {
            System.out.print(num + " ");
        }


    }
}
