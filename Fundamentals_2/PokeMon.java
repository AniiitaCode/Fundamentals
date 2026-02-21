package Fundamentals.Fundamentals_2;

import java.util.Scanner;

public class PokeMon {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int power = Integer.parseInt(scanner.nextLine());
        int distanceTargets = Integer.parseInt(scanner.nextLine());
        int exhaustionFactor = Integer.parseInt(scanner.nextLine());


        int startPower = power;
        int result = 0;
        int countTargets = 0;
        while (power >= distanceTargets) {
            countTargets++;
            power -= distanceTargets;
            result = power;


            if (power == startPower - (startPower * 0.50)) {
                if (exhaustionFactor != 0) {
                    power /= exhaustionFactor;
                    result = power;
                } else {
                    continue;
                }
            }

        }
        System.out.println(result);
        System.out.println(countTargets);

    }
}
