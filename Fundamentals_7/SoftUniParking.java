package Fundamentals.Fundamentals_7;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class SoftUniParking {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int commands = Integer.parseInt(scanner.nextLine());

        LinkedHashMap<String, String> register = new LinkedHashMap<>();

        for (int i = 1; i <= commands; i++) {
            String[] commandData = scanner.nextLine().split(" ");
            String comm = commandData[0];
            String username = commandData[1];


            if (comm.equals("register")) {
                String licenseNumber = commandData[2];
                if (!register.containsKey(username)) {
                    register.put(username, licenseNumber);
                    System.out.printf("%s registered %s successfully%n", username, licenseNumber);
                } else {
                    System.out.printf("ERROR: already registered with plate number %s%n", register.get(username));
                }
            }

            if (comm.equals("unregister")) {
                if (!register.containsKey(username)) {
                    System.out.printf("ERROR: user %s not found%n", username);
                } else {
                    System.out.printf("%s unregistered successfully%n", username);
                    register.remove(username);
                }
            }


        }

        for (Map.Entry<String, String> entry : register.entrySet()) {
            System.out.printf("%s => %s%n", entry.getKey(), entry.getValue());
        }


    }
}
