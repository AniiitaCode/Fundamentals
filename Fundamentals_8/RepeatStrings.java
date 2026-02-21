package Fundamentals.Fundamentals_8;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class RepeatStrings {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<String> text = Arrays.stream(scanner.nextLine().split(" ")).collect(Collectors.toList());
        StringBuilder allText = new StringBuilder();


        for (int i = 0; i <= text.size() - 1; i++) {
            int repeatString = text.get(i).length();

            for (int j = 1; j <= repeatString; j++) {
                allText.append(text.get(i));
            }

        }
        System.out.println(allText);


    }
}
