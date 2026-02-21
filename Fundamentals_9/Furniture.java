package Fundamentals.Fundamentals_9;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Furniture {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<String> furnitures = new ArrayList<>();
        double totalSum = 0.00;
        String command = scanner.nextLine();
        while (!command.equals("Purchase")) {
            String furniture = command;

            Pattern pattern = Pattern.compile("(?<furniture>[A-Za-z]+)<<(?<price>[0-9]+\\.?[0-9]+)!(?<quantity>[0-9]+)");
            Matcher matcher = pattern.matcher(furniture);

            while (matcher.find()) {
                String furn = matcher.group("furniture");
                double price = Double.parseDouble(matcher.group("price"));
                int quantity = Integer.parseInt(matcher.group("quantity"));

                furnitures.add(furn);
                totalSum += price * quantity;

            }


            command = scanner.nextLine();
        }

        System.out.println("Bought furniture:");
        for (String furn : furnitures) {
            System.out.println(furn);
        }

        System.out.printf("Total money spend: %.2f", totalSum);


    }
}
