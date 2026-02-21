package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class MultiplicationSign {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int numb1 = Integer.parseInt(scanner.nextLine());
        int numb2 = Integer.parseInt(scanner.nextLine());
        int numb3 = Integer.parseInt(scanner.nextLine());

        printResult(numb1, numb2, numb3);
    }

    public static void printResult(int numb1, int numb2, int numb3) {

        int count = 0;
        if (numb1 == 0 || numb2 == 0 || numb3 == 0) {
            System.out.println("zero");
            return;
        }
        if (numb1 < 0) {
            count++;
        }
        if (numb2 < 0) {
            count++;
        }
        if (numb3 < 0) {
            count++;
        }

        if (count == 1 || count == 3) {
            System.out.println("negative");
        }
        if (count == 0 || count == 2) {
            System.out.println("positive");
        }
    }
}
