package Fundamentals.Fundamentals_2;

import java.util.Scanner;

public class BeerKegs {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());

        double maxVolume = Double.MIN_VALUE;
        String topModel = "";

        for (int i = 1; i <= n; i++) {
            String model = scanner.nextLine();
            double radius = Double.parseDouble(scanner.nextLine());
            int height = Integer.parseInt(scanner.nextLine());

            double volume = radius * radius * height * Math.PI;

            if (volume > maxVolume) {
                maxVolume = volume;
                topModel = model;
            }
        }

        System.out.printf("%s", topModel);

    }
}
