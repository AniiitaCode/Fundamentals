package Fundamentals.Fundamentals_5;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class SortNumbers {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Double> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Double::parseDouble)
                .collect(Collectors.toList());

        Collections.sort(numbers);

        // for (int i = 0; i < numbers.size() - 1; i++) {
        //    System.out.printf("%d <= ", numbers.get(i));
        //}
        // System.out.printf("%d", numbers.get(numbers.size() - 1));


        System.out.print(String.join(" <= ",
                numbers.stream().map(String::valueOf).collect(Collectors.toList())));


    }
}
