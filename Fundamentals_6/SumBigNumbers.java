package Fundamentals.Fundamentals_6;

import java.math.BigDecimal;
import java.util.Scanner;

public class SumBigNumbers {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        BigDecimal firstNum = new BigDecimal(scanner.nextLine());
        BigDecimal secondNum = new BigDecimal(scanner.nextLine());

        System.out.println(firstNum.add(secondNum));

    }
}
