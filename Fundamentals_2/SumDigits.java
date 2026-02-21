package Fundamentals.Fundamentals_2;

import java.util.Scanner;

public class SumDigits {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        long numb = Long.parseLong(scanner.nextLine());

        long sum = 0;
        while (numb > 0)  {
            long lastDigit = numb % 10;
            sum += lastDigit;
            numb /= 10;
        }
        System.out.println(sum);


    }
}
