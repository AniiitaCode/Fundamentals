package Fundamentals.Fundamentals_7;

import java.util.*;

public class CompanyUsers {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String command = scanner.nextLine();

        LinkedHashMap<String, List<String>> register = new LinkedHashMap<>();

        while (!command.equals("End")) {
            String[] commandData = command.split(" -> ");
            String companyName = commandData[0];
            String ID = commandData[1];

            if (register.containsKey(companyName)) {
                List<String> currentEmployees = register.get(companyName);
                if (!currentEmployees.contains(ID)) {
                    currentEmployees.add(ID);
                }
            } else {
                register.put(companyName, new ArrayList<>());
                register.get(companyName).add(ID);
            }


            command = scanner.nextLine();
        }

        register.entrySet()
                .forEach(entry -> {
                    System.out.println(entry.getKey());
                    entry.getValue().forEach(company -> System.out.println("-- " + company));
                });


    }
}
