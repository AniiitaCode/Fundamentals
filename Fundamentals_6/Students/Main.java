package Fundamentals.Fundamentals_6.Students;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());

        List<Student> students = new ArrayList<>();


        for (int i = 1; i <= n; i++) {
            String[] dataArgs = scanner.nextLine().split(" ");
            String firstName = dataArgs[0];
            String secondName = dataArgs[1];
            double grade = Double.parseDouble(dataArgs[2]);

            Student student = new Student(firstName, secondName, grade);

            students.add(student);

            Collections.sort(students, Comparator.comparingDouble(Student::getGrade)
                    .reversed());


        }

        for (Student student : students) {
            System.out.printf("%s %s: %.2f%n", student.getFirstName(), student.getSecondName(), student.getGrade());
        }


    }
}
