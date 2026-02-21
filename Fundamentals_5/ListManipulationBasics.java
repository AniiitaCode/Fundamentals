package Fundamentals.Fundamentals_5;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ListManipulationBasics {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        String command = scanner.nextLine();
        while (!command.equals("end")) {
            String[] commandData = command.split(" ");
            String comm = commandData[0];

            if (comm.equals("Add")) {
                int numb = Integer.parseInt(commandData[1]);
                numbers.add(numb);
            }
            if (comm.equals("Remove")) {
                int numb = Integer.parseInt(commandData[1]);
                for (int i = 0; i <= numbers.size() - 1; i++) {

                    if (numbers.get(i) == numb) {
                        numbers.remove(numbers.get(i));
                    }
                }
            }
            if (comm.equals("RemoveAt")) {
                int index = Integer.parseInt(commandData[1]);
                numbers.remove(index);

            }
            if (comm.equals("Insert")) {
                int numb = Integer.parseInt(commandData[1]);
                int index = Integer.parseInt(commandData[2]);
                numbers.add(index, numb);
            }


            command = scanner.nextLine();
        }
        for (int num : numbers) {
            System.out.print(num + " ");
        }


    }
}
