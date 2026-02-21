package Fundamentals.Fundamentals_2;

import java.util.Scanner;

public class Snowballs {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int snowballsCounter = Integer.parseInt(scanner.nextLine());

        int snowballTop = 0;
        int snowballTimeTop = 0;
        int snowballQualityTop = 0;
        double maxSnowball = Double.MIN_VALUE;
        double snowballValue = 0.00;
        for (int i = 1; i <= snowballsCounter; i++) {
            int snowball = Integer.parseInt(scanner.nextLine());
            int snowballTime = Integer.parseInt(scanner.nextLine());
            int snowballQuality = Integer.parseInt(scanner.nextLine());

            snowballValue = Math.pow((snowball * 1.0 / snowballTime), snowballQuality);

            if (snowballValue > maxSnowball) {
                maxSnowball = snowballValue;
                snowballTop = snowball;
                snowballTimeTop = snowballTime;
                snowballQualityTop = snowballQuality;
            }
        }

        System.out.printf("%d : %d = %.0f (%d)", snowballTop, snowballTimeTop, maxSnowball, snowballQualityTop);


    }
}
