package Fundamentals.Fundamentals_7;

import java.util.*;
import java.util.stream.Collectors;

public class CountRealNumbers {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Double> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Double::parseDouble)
                .collect(Collectors.toList());

        TreeMap<Double, Integer> counts = new TreeMap<>();

        for (double numb : numbers) {
            if (!counts.containsKey(numb)) {
                counts.put(numb, 1);
            } else {
                int occurrences = counts.get(numb);
                occurrences++;
                counts.put(numb, occurrences);
            }
        }

        for (Map.Entry<Double, Integer> entry : counts.entrySet()) {
            System.out.printf("%.0f -> %d%n", entry.getKey(), entry.getValue());
        }

    }
}
