package Fundamentals.Fundamentals_7;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Scanner;

public class ForceBook {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        LinkedHashMap<String, List<String>> forces = new LinkedHashMap<>();

        String command = scanner.nextLine();
        while (!command.equals("Lumpawaroo")) {


            if (command.contains("|")) {
                String[] commandData = command.split(" \\| ");
                String forceSide = commandData[0];
                String forceUser = commandData[1];

                forces.putIfAbsent(forceSide, new ArrayList<>());
                boolean isMatch = forces.entrySet()
                        .stream().noneMatch(entry -> entry.getValue().contains(forceUser));

                if (isMatch) {
                    forces.get(forceSide).add(forceUser);
                }

            } else if (command.contains("->")) {
                String[] commandData = command.split(" -> ");
                String forceSide = commandData[1];
                String forceUser = commandData[0];

                forces.forEach((k, v) -> v.remove(forceUser));
                forces.putIfAbsent(forceSide, new ArrayList<>());
                forces.get(forceSide).add(forceUser);
                System.out.printf("%s joins the %s side!%n", forceUser, forceSide);
            }


            command = scanner.nextLine();
        }

        forces.forEach((k, v) -> {
            if (v.size() != 0) {
                System.out.printf("Side: %s, Members: %d%n", k, v.size());
                v.forEach(user -> System.out.printf("! %s%n", user));
            }
        });


    }
}
