package Fundamentals.Fundamentals_7;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Orders {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        LinkedHashMap<String, Double> orders = new LinkedHashMap<>();
        LinkedHashMap<String, Integer> prices = new LinkedHashMap<>();

        String command = scanner.nextLine();
        while (!command.equals("buy")) {
            String[] commandData = command.split(" ");
            String product = commandData[0];
            double price = Double.parseDouble(commandData[1]);
            int quantity = Integer.parseInt(commandData[2]);

            orders.put(product, price);

            if (!prices.containsKey(product)) {
                prices.put(product, quantity);
            } else {
                prices.put(product, prices.get(product) + quantity);
            }


            command = scanner.nextLine();
        }

        for (Map.Entry<String, Double> entry : orders.entrySet()) {
            double totalSum = entry.getValue() * prices.get(entry.getKey());
            System.out.printf("%s -> %.2f%n", entry.getKey(), totalSum);
        }


    }
}
