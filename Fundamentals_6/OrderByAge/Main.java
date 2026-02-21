package Fundamentals.Fundamentals_6.OrderByAge;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Ages> agesList = new ArrayList<>();

        String command = scanner.nextLine();
        while (!command.equals("End")) {
            String name = command.split("\\s+")[0];
            String ID = command.split("\\s+")[1];
            int age = Integer.parseInt(command.split("\\s+")[2]);

            Ages ages = new Ages(name, ID, age);
            agesList.add(ages);


            command = scanner.nextLine();
        }

        //  agesList.sort(Comparator.comparing(Ages::getAge));


        Collections.sort(agesList, Comparator.comparingInt(Ages::getAge));

        for (Ages ages : agesList) {
            System.out.printf("%s with ID: %s is %d years old.%n", ages.getName(), ages.getID(), ages.getAge());
        }


    }
}
