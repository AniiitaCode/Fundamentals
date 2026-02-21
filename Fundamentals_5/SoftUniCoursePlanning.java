package Fundamentals.Fundamentals_5;

import java.util.List;
import java.util.Scanner;

public class SoftUniCoursePlanning {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<String> lessons = new java.util.ArrayList<>(List.of(scanner.nextLine().split(", ")));

        String command = scanner.nextLine();
        while (!command.equals("course start")) {
            String[] commandData = command.split(":");
            String comm = commandData[0];
            String course = commandData[1];


            if (comm.equals("Add")) {
                if (!lessons.contains(course)) {
                    lessons.add(course);
                }
            }
            if (comm.equals("Insert")) {
                int index = Integer.parseInt(commandData[2]);

                if (!lessons.contains(course)) {
                    lessons.add(index, course);
                }
            }
            if (comm.equals("Remove")) {

                if (lessons.contains(course)) {
                    lessons.remove(course);
                }
                int indexLesson = lessons.indexOf(course);
                if (lessons.get(indexLesson + 1).equals(course + "-Exercise")) {
                    lessons.remove(indexLesson + 1);
                }
            }
            if (comm.equals("Swap")) {
                // String course1 = commandData[1];
                String course2 = commandData[2];

                if (lessons.contains(course) && lessons.contains(course2)) {
                    int index1 = lessons.indexOf(course);
                    int index2 = lessons.indexOf(course2);

                    lessons.set(index1, course2);
                    lessons.set(index2, course);

                    String ex1 = course + "-Exercise";
                    String ex2 = course2 + "-Exercise";

                    if (lessons.contains(ex1)) {
                        lessons.remove(lessons.indexOf(ex1));
                        lessons.add(lessons.indexOf(course + 1), ex1);
                    }
                    if (lessons.contains(ex2)) {
                        lessons.remove(lessons.indexOf(ex2));
                        lessons.add(lessons.indexOf(course2) + 1, ex2);
                    }
                }
            }
            if (comm.equals("Exercise")) {

                String exercise = course + "-Exercise";

                int indexCourse = lessons.indexOf(course);

                if (lessons.contains(course)) {
                    if (indexCourse == lessons.size() - 1) {
                        lessons.add(indexCourse + 1, exercise);
                    } else if (!lessons.get(indexCourse + 1).equals(exercise)) {
                        lessons.add(indexCourse + 1, exercise);
                    }
                } else {
                    lessons.add(course);
                    lessons.add(exercise);
                }
            }

            command = scanner.nextLine();
        }

        for (int i = 0; i <= lessons.size() - 1; i++) {

            System.out.printf("%d.%s%n", i + 1, lessons.get(i));
        }


    }
}
