package Fundamentals.Fundamentals_2;

import java.util.Scanner;

public class WaterOverflow {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());

        int allWater = 0;
        int allCapacity = 255;
        for (int i = 1; i <= n; i++) {
            int quantityWater = Integer.parseInt(scanner.nextLine());

            if (allCapacity < quantityWater)  {
                System.out.println("Insufficient capacity!");
                continue;
            }
                allWater += quantityWater;
                allCapacity -= quantityWater;

        }
        System.out.println(allWater);


    }
}
