package Fundamentals.Fundamentals_9;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ValidatePassword {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int numberPassword = Integer.parseInt(scanner.nextLine());
        String regex = "_\\.+(?<passwordText>[A-Z][A-Za-z0-9]{4,}[A-Z])_\\.+";
        Pattern pattern = Pattern.compile(regex);

        for (int i = 1; i <= numberPassword; i++) {
            String password = scanner.nextLine();

            Matcher matcher = pattern.matcher(password);

            if (matcher.find()) {
                String textPassword = matcher.group("passwordText");
                StringBuilder digitsCategory = new StringBuilder();

                for (char symbol : textPassword.toCharArray()) {
                    if (Character.isDigit(symbol)) {
                        digitsCategory.append(symbol);
                    }
                }

                if (digitsCategory.length() == 0) {
                    System.out.println("Group: default");
                } else {
                    System.out.printf("Group: %s%n", digitsCategory);
                }
            } else {
                System.out.println("Invalid pass!");
            }
        }


    }
}
