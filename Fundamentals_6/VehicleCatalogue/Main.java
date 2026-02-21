package Fundamentals.Fundamentals_6.VehicleCatalogue;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Vehicle> vehicles = new ArrayList<>();
        String command = scanner.nextLine();
        while (!command.equals("End")) {
            String[] commandData = command.split(" ");
            String type = commandData[0];
            String model = commandData[1];
            String color = commandData[2];
            int horsePower = Integer.parseInt(commandData[3]);

            Vehicle vehicle = new Vehicle(type, model, color, horsePower);
            vehicles.add(vehicle);


            command = scanner.nextLine();
        }

        String enteredModel = scanner.nextLine();
        while (!enteredModel.equals("Close the Catalogue")) {

            String formatType = "";
            for (Vehicle vehicle : vehicles) {
                if (vehicle.getType().equals("car")) {
                    formatType = "Car";
                } else if (vehicle.getType().equals("truck")) {
                    formatType = "Truck";
                }

                if (enteredModel.equals(vehicle.getModel())) {
                    System.out.printf("Type: %s%n", formatType);
                    System.out.printf("Model: %s%n", vehicle.getModel());
                    System.out.printf("Color: %s%n", vehicle.getColor());
                    System.out.printf("Horsepower: %d%n", vehicle.getHorsePower());
                    break;
                }
            }


            enteredModel = scanner.nextLine();
        }


        System.out.printf("Cars have average horsepower of: %.2f.%n", getAverageHP(vehicles, "cars"));
        System.out.printf("Trucks have average horsepower of: %.2f.", getAverageHP(vehicles, "trucks"));


    }

    private static double getAverageHP(List<Vehicle> vehicles, String type) {

        double sum = 0.00;
        int count = 0;
        if (type.equals("cars")) {
            for (Vehicle vehicle : vehicles) {
                if (vehicle.getType().equals("car")) {
                    sum += vehicle.getHorsePower();
                    count++;
                }
            }
        } else if (type.equals("trucks")) {
            for (Vehicle vehicle : vehicles) {
                if (vehicle.getType().equals("truck")) {
                    sum += vehicle.getHorsePower();
                    count++;
                }
            }
        }

        if (sum == 0) {
            return 0;
        }

        return sum / count;
    }
}
