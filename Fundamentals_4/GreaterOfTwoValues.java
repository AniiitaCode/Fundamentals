package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class GreaterOfTwoValues {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        var command = scanner.nextLine();

        if (command.equals("int")) {
            int number1 = Integer.parseInt(scanner.nextLine());
            int number2 = Integer.parseInt(scanner.nextLine());
            getGreaterNumber1Number2(number1, number2);
            System.out.println(getGreaterNumber1Number2(number1, number2));
        }
        if (command.equals("string")) {
            String firstName = scanner.nextLine();
            String secondName = scanner.nextLine();
            getGreaterFirstNameSecondName(firstName, secondName);
            System.out.println(getGreaterFirstNameSecondName(firstName, secondName));
        }
        if (command.equals("char")) {
            char symbol1 = scanner.nextLine().charAt(0);
            char symbol2 = scanner.nextLine().charAt(0);
            getGreaterSymbol1Symbol2(symbol1, symbol2);
            System.out.println(getGreaterSymbol1Symbol2(symbol1, symbol2));
        }


    }


    public static int getGreaterNumber1Number2(int number1, int number2) {
        return Math.max(number1, number2);
    }

    public static String getGreaterFirstNameSecondName(String firstName, String secondName) {

        if (firstName.compareTo(secondName) >= 0) {
            return firstName;
        }
        return secondName;
    }

    public static char getGreaterSymbol1Symbol2(char symbol1, char symbol2) {
        return (char) Math.max((int) symbol1, (int) symbol2);
    }


}

