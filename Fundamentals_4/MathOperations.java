package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class MathOperations {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int numb1 = Integer.parseInt(scanner.nextLine());
        char operator = scanner.nextLine().charAt(0);
        int numb2 = Integer.parseInt(scanner.nextLine());

        getResultMathOperations(numb1, operator, numb2);
        System.out.println(getResultMathOperations(numb1, operator, numb2));

    }

    public static int getResultMathOperations(int numb1, char operator, int numb2) {
        int result = 0;

        if (operator == '/') {
            result = numb1 / numb2;
        }
        if (operator == '*') {
            result = numb1 * numb2;
        }
        if (operator == '+') {
            result = numb1 + numb2;
        }
        if (operator == '-') {
            result = numb1 - numb2;
        }
        return result;
    }


}
