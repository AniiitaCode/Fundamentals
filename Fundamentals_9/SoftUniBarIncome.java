package Fundamentals.Fundamentals_9;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SoftUniBarIncome {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String command = scanner.nextLine();
        double totalIncome = 0.00;
        while (!command.equals("end of shift")) {
            String order = command;

            Pattern pattern = Pattern.compile("%(?<customer>[A-Z][a-z]*)%[^|$%.]*<(?<product>\\w+)>[^|$%.]*\\|(?<count>[0-9]+)\\|[^|$%.]*?(?<price>[0-9]+\\.?[0-9]*)\\$");
            Matcher matcher = pattern.matcher(order);


            while (matcher.find()) {
                String customer = matcher.group("customer");
                String product = matcher.group("product");
                int count = Integer.parseInt(matcher.group("count"));
                double price = Double.parseDouble(matcher.group("price"));

                double totalSum = count * price;

                System.out.printf("%s: %s - %.2f%n", customer, product, totalSum);
                totalIncome += totalSum;
            }


            command = scanner.nextLine();
        }

        System.out.printf("Total income: %.2f", totalIncome);


    }
}
