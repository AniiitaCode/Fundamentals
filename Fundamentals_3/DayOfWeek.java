package Fundamentals.Fundamentals_3;

import java.util.Scanner;

public class DayOfWeek {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int dayNumber = Integer.parseInt(scanner.nextLine());
        String[] dayOfWeek = new String[8];

        dayOfWeek[1] = "Monday";
        dayOfWeek[2] = "Tuesday";
        dayOfWeek[3] = "Wednesday";
        dayOfWeek[4] = "Thursday";
        dayOfWeek[5] = "Friday";
        dayOfWeek[6] = "Saturday";
        dayOfWeek[7] = "Sunday";

        if (dayNumber > 0 && dayNumber <= 7)  {
            System.out.println(dayOfWeek[dayNumber]);
        }  else  {
            System.out.println("Invalid Day!");
        }

    }
}
