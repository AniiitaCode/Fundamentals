package Fundamentals.Fundamentals_5;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class RemoveNegativesAndReverse {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        for (int i = numbers.size() - 1; i >= 0; i--) {
            if (numbers.get(i) < 0) {
                numbers.remove(i);
            }
        }

        if (numbers.isEmpty()) {
            System.out.println("empty");
        } else {


            Collections.reverse(numbers);
        }


        for (int numb : numbers) {
            System.out.print(numb + " ");
        }


    }
}
