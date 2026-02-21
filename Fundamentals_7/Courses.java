package Fundamentals.Fundamentals_7;

import java.util.*;

public class Courses {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        LinkedHashMap<String, List<String>> courses = new LinkedHashMap<>();


        String command = scanner.nextLine();
        while (!command.equals("end")) {
            String[] commandData = command.split(" : ");
            String course = commandData[0];
            String studentName = commandData[1];

            if (!courses.containsKey(course)) {
                courses.put(course, new ArrayList<>());
            }
            courses.get(course).add(studentName);


            command = scanner.nextLine();
        }

        courses.entrySet()
                .forEach(entry -> {
                    System.out.println(entry.getKey() + ": " + entry.getValue().size());
                    entry.getValue().forEach(student -> System.out.println("-- " + student));
                });


    }
}
