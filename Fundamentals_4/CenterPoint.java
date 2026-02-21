package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class CenterPoint {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double x1 = Double.parseDouble(scanner.nextLine());
        double y1 = Double.parseDouble(scanner.nextLine());
        double x2 = Double.parseDouble(scanner.nextLine());
        double y2 = Double.parseDouble(scanner.nextLine());

        printPoint(x1, y1, x2, y2);

    }


    public static void printPoint(double x1, double y1, double x2, double y2) {
        double distancePoint1 = Math.sqrt(x1 * x1 + y1 * y2);
        double distancePoint2 = Math.sqrt(x2 * x2 + y2 * y2);

        if (distancePoint1 < distancePoint2) {
            System.out.printf("(%.0f, %.0f)", x1, y1);
        } else {
            System.out.printf("(%.0f, %.0f)", x2, y2);
        }


    }

}
