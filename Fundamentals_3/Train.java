package Fundamentals.Fundamentals_3;

import java.util.Scanner;

public class Train {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int wagonsCounter = Integer.parseInt(scanner.nextLine());


        int allPerson = 0;
        for (int i = 1; i <= wagonsCounter; i++) {
            int person = Integer.parseInt(scanner.nextLine());
            allPerson += person;


            System.out.print(person + " ");
        }
        System.out.printf("%n%d", allPerson);


    }
}
