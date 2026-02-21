package Fundamentals.Fundamentals_2;

import java.util.Scanner;

public class DecryptingMessages {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int key = Integer.parseInt(scanner.nextLine());
        int n = Integer.parseInt(scanner.nextLine());

        int allSum = 0;
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            char symbol = scanner.nextLine().charAt(0);

            sum += ((int) symbol + key);
            allSum += (char) sum;

            System.out.print((char) allSum);
            sum = 0;
            allSum = 0;
        }


    }
}
