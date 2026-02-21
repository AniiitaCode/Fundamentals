package Fundamentals.Fundamentals_8;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ExtractFile {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<String> files = Arrays.stream(scanner.nextLine().split("\\\\"))
                .collect(Collectors.toList());

        List<String> data = Arrays.stream(files.get(files.size() - 1).split("\\."))
                .collect(Collectors.toList());



        System.out.printf("File name: %s%n", data.get(0));
        System.out.printf("File extension: %s", data.get(1));



    }
}
