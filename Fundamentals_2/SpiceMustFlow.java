package Fundamentals.Fundamentals_2;

import java.util.Scanner;

public class SpiceMustFlow {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int startingYield = Integer.parseInt(scanner.nextLine());
        int allYield = startingYield;
        int count = 0;
        int consumation = startingYield;
        int allConsumation = 0;

        while (allYield >= 100) {
            count++;

            consumation = allYield - 26;
            allConsumation += consumation;
            allYield -= 10;
        }
        allConsumation -= 26;

        if (allConsumation < 0) {
            allConsumation = 0;
        }
        System.out.println(count);
        System.out.println(allConsumation);


    }
}
