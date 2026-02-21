package Fundamentals.Fundamentals_9;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExtractEmails {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String email = scanner.nextLine();

        Pattern pattern = Pattern.compile("[0-9A-Za-z]+[.\\-_]?[0-9A-Za-z]+@[A-Za-z]+-?[A-Za-z]+(\\.[A-Za-z]+-?[A-Za-z]+)+");
        Matcher matcher = pattern.matcher(email);

        while (matcher.find()) {
            System.out.println(matcher.group());
        }


    }
}
