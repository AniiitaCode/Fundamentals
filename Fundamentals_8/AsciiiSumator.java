package Fundamentals.Fundamentals_8;

import java.util.Scanner;

public class AsciiiSumator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        char firstSymbol = scanner.nextLine().charAt(0);
        char secondSymbol = scanner.nextLine().charAt(0);
        String text = scanner.nextLine();

        int sum = 0;
        for (char symbol : text.toCharArray()) {

            if (symbol > firstSymbol && symbol < secondSymbol) {
                sum += symbol;
            }
        }
        System.out.println(sum);


    }
}
