package Fundamentals.Fundamentals_9;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MatchDates {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String dates = scanner.nextLine();

        Pattern pattern = Pattern.compile("(?<day>[0-9]{2})([.\\-\\/])(?<month>[A-z][a-z]{2})\\2(?<year>[0-9]{4})");
        Matcher matcher = pattern.matcher(dates);

        while (matcher.find()) {
            String day = matcher.group("day");
            String month = matcher.group("month");
            String year = matcher.group("year");


            System.out.printf("Day: %s, Month: %s, Year: %s%n", day, month, year);
        }


    }
}
