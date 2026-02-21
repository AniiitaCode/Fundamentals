package Fundamentals.Fundamentals_6;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentMain {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        String command = scanner.nextLine();
        while (!command.equals("end")) {

            String[] studentArg = command.split(" ");
            String firstName = studentArg[0];
            String lastName = studentArg[1];
            int age = Integer.parseInt(studentArg[2]);
            String town = studentArg[3];

            boolean exists = false;
            for (Student student : students) {
                if (student.getFirstName().equals(firstName) && student.getLastName().equals(lastName)) {
                    student.setAge(age);
                    student.setTown(town);

                    exists = true;
                    break;
                }
            }

            if (!exists) {
                Student student = new Student(firstName, lastName, age, town);

                students.add(student);
            }

            command = scanner.nextLine();
        }

        String filterCity = scanner.nextLine();

        for (Student student : students) {
            if (student.getTown().equals(filterCity)) {
                System.out.printf("%s %s is %d years old%n", student.getFirstName(), student.getLastName(), student.getAge());
            }
        }


    }
}
