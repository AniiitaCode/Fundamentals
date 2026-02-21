package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class DataTypes {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        var command = scanner.nextLine();

        if (command.equals("int")) {
            int number = Integer.parseInt(scanner.nextLine());
            getCommandInt(number);
            System.out.println(getCommandInt(number));

        }
        if (command.equals("real")) {
            double number = Double.parseDouble(scanner.nextLine());
            getCommandReal(number);
            System.out.printf("%.2f", getCommandReal(number));

        }
        if (command.equals("string")) {
            String text = scanner.nextLine();
            getCommandString(text);
            System.out.printf("$%s$", getCommandString(text));

        }

    }

    public static int getCommandInt(int number) {
        return number * 2;
    }

    public static double getCommandReal(double number) {
        return number * 1.5;
    }

    public static String getCommandString(String text) {
        return text;
    }
}
