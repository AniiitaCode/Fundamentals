package Fundamentals.Fundamentals_7;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class AMinerTask {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        LinkedHashMap<String, Integer> resource = new LinkedHashMap<>();

        String command = scanner.nextLine();
        while (!command.equals("stop")) {
            String res = command;
            int quantity = Integer.parseInt(scanner.nextLine());

            if (!resource.containsKey(res)) {
                resource.put(res, quantity);
            } else {
                int currentQuantity = resource.get(res);
                resource.put(res, currentQuantity + quantity);
            }


            command = scanner.nextLine();
        }

        for (Map.Entry<String, Integer> entry : resource.entrySet()) {
            System.out.printf("%s -> %d%n", entry.getKey(), entry.getValue());
        }


    }
}
