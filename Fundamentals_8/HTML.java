package Fundamentals.Fundamentals_8;

import java.util.Scanner;

public class HTML {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String title = scanner.nextLine();
        String article = scanner.nextLine();

        System.out.println("<h1>");
        System.out.printf("    %s%n", title);
        System.out.println("</h1>");
        System.out.println("<article>");
        System.out.printf("    %s%n", article);
        System.out.println("</article>");

        String command = scanner.nextLine();
        while (!command.equals("end of comments")) {
            String comment = command;

            System.out.println("<div>");
            System.out.printf("    %s%n", comment);
            System.out.println("</div>");


            command = scanner.nextLine();
        }

    }
}
