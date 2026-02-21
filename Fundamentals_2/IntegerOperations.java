package Fundamentals.Fundamentals_2;

import java.util.Scanner;

public class IntegerOperations {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int firstNumb = Integer.parseInt(scanner.nextLine());
        int secondNumb = Integer.parseInt(scanner.nextLine());
        int thirdNumb = Integer.parseInt(scanner.nextLine());
        int forthNumb = Integer.parseInt(scanner.nextLine());

        int firstResult = firstNumb + secondNumb;
        int secondResult = firstResult / thirdNumb;
        int thirdResult = secondResult * forthNumb;

        System.out.printf("%d", thirdResult);

    }
}
