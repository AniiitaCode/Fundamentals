package Fundamentals.Fundamentals_5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class ListOfProducts {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int countProducts = Integer.parseInt(scanner.nextLine());
        List<String> products = new ArrayList<>();

        for (int i = 1; i <= countProducts; i++) {
            String product = scanner.nextLine();
            products.add(product);
        }

        Collections.sort(products);


        for (int i = 0; i < products.size(); i++) {
            System.out.printf("%d.%s%n", i + 1, products.get(i));
        }


    }
}
