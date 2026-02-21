package Fundamentals.Fundamentals_6.OpinionPoll;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());

        List<Person> person = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            String[] dataArgs = scanner.nextLine().split(" ");
            String name = dataArgs[0];
            int age = Integer.parseInt(dataArgs[1]);

            Person person1 = new Person(name, age);

            if (person1.getAge() > 30) {
                person.add(person1);
            }

        }

        for (Person person1 : person) {
            System.out.printf("%s - %d%n", person1.getName(), person1.getAge());
        }


    }
}
