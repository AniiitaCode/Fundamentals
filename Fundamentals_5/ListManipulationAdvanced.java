package Fundamentals.Fundamentals_5;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ListManipulationAdvanced {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        String command = scanner.nextLine();
        while (!command.equals("end")) {
            String[] commandData = command.split(" ");
            String comm = commandData[0];

            if (comm.equals("Contains")) {
                int numb = Integer.parseInt(commandData[1]);

                if (numbers.contains(numb)) {
                    System.out.println("Yes");
                } else {
                    System.out.println("No such number");
                }
            }
            if (comm.contains("Print")) {
                String evenOrOdd = commandData[1];
                if (evenOrOdd.equals("even")) {
                    for (int i = 0; i < numbers.size(); i++) {
                        if (numbers.get(i) % 2 == 0) {
                            System.out.print(numbers.get(i) + " ");
                        }
                    }
                    System.out.println();
                }
            }
            if (comm.equals("Print")) {
                String evenOrOdd = commandData[1];
                if (evenOrOdd.equals("odd")) {
                    for (int i = 0; i < numbers.size(); i++) {
                        if (numbers.get(i) % 2 != 0) {
                            System.out.print(numbers.get(i) + " ");
                        }
                    }
                    System.out.println();
                }
            }
            if (comm.equals("Get")) {
                String comm1 = commandData[1];
                int sum = 0;
                if (comm1.equals("sum")) {
                    for (int i = 0; i < numbers.size(); i++) {
                        sum += numbers.get(i);
                    }
                    System.out.println(sum);
                }
            }
            if (comm.equals("Filter")) {
                String condition = commandData[1];
                int numb = Integer.parseInt(commandData[2]);

                for (int i = 0; i < numbers.size(); i++) {

                    if (condition.equals("<")) {
                        if (numbers.get(i) < numb) {
                            System.out.print(numbers.get(i) + " ");
                        }
                    }
                    if (condition.equals(">")) {
                        if (numbers.get(i) > numb) {
                            System.out.print(numbers.get(i) + " ");
                        }
                    }
                    if (condition.equals(">=")) {
                        if (numbers.get(i) >= numb) {
                            System.out.print(numbers.get(i) + " ");
                        }
                    }
                    if (condition.equals("<=")) {
                        if (numbers.get(i) <= numb) {
                            System.out.print(numbers.get(i) + " ");
                        }
                    }


                }
                System.out.println();
            }


            command = scanner.nextLine();

        }


    }
}
