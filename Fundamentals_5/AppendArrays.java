package Fundamentals.Fundamentals_5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class AppendArrays {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<String> numbers = List.of(scanner.nextLine().split("\\|"));

        List<String> newListNumbers = new ArrayList<>();

        for (int i = numbers.size() - 1; i >= 0; i--) {

            String[] numbersData = numbers.get(i).split("\\+s");
            newListNumbers.add(Arrays.toString(numbersData) + " ");

        }


        System.out.print(String.join("", newListNumbers).replace("[", "")
                .replace("]", "").replaceAll("\\s+", " "));


    }
}
