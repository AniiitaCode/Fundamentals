package Fundamentals.Fundamentals_5;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HouseParty {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int commandCount = Integer.parseInt(scanner.nextLine());

        List<String> names = new ArrayList<>();

        for (int i = 1; i <= commandCount; i++) {
            String command = scanner.nextLine();
            String[] commandData = command.split(" ");
            String name = commandData[0];

            if (command.contains("is going")) {
                if (!names.contains(name)) {
                    names.add(name);
                } else {
                    System.out.println(name + " is already in the list!");
                }
            }

            if (command.contains("not")) {
                if (names.contains(name)) {
                    names.remove(name);
                } else {
                    System.out.println(name + " is not in the list!");
                }
            }
        }


        for (String name : names) {
            System.out.println(name);
        }


    }
}
