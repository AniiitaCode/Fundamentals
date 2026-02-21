package Fundamentals.Fundamentals_3;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ArrayRotation {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        int rotationCounter = Integer.parseInt(scanner.nextLine());

        for (int i = 1; i <= rotationCounter; i++) {;
            numbers.add(numbers.get(0));
            numbers.remove(numbers.get(0));

        }
        for (int numb : numbers)  {
            System.out.print(numb + " ");
        }

    }
}
