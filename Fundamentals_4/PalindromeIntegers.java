package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class PalindromeIntegers {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String command = scanner.nextLine();

        String newNumber = "";
        int lastDigit = 0;
        while (!command.equals("END")) {
            int numb = Integer.parseInt(command);
            String numb1 = numb + "";


            while (numb > 0) {
                lastDigit = numb % 10;
                newNumber += lastDigit;
                numb /= 10;
            }


            if (numb1.equals(newNumber)) {
                System.out.println("true");
            } else {
                System.out.println("false");
            }

            newNumber = "";
            command = scanner.nextLine();
        }


    }
}
