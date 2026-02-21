package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class CalculateRectangleArea {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int width = Integer.parseInt(scanner.nextLine());
        int length = Integer.parseInt(scanner.nextLine());

        getCalculateRectangleArea(width, length);
        System.out.println(getCalculateRectangleArea(width, length));


    }

    public static int getCalculateRectangleArea(int width, int length)  {
        int result = width * length;
        return result;
    }
}
