package Fundamentals.Fundamentals_2;

import java.util.Scanner;

public class BalancedBrackets {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());

        int openScope = 0;
        int closeScope = 0;
        for (int i = 1; i <= n; i++) {
            String text = scanner.nextLine();

            if (text.equals("(")) {
                openScope++;
            }
            if (text.equals(")")) {
                closeScope++;
            }
        }

        if (openScope == closeScope) {
            System.out.println("BALANCED");
        } else {
            System.out.println("UNBALANCED");
        }


    }
}
