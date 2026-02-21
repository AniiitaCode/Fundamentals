package Fundamentals.Fundamentals_3;

import java.util.Arrays;
import java.util.Scanner;

public class EncryptSortAndPrintArray {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        int[] names = new int[n];


        for (int i = 0; i < n; i++) {
            String sequence = scanner.nextLine();
            int length = sequence.length();
            int sum = 0;

            for (int j = 0; j < sequence.length(); j++) {
                char currentChar = sequence.charAt(j);

                if (currentChar == 'a' || currentChar == 'o' || currentChar == 'e' || currentChar == 'i'
                        || currentChar == 'u' || currentChar == 'A' || currentChar == 'O'
                        || currentChar == 'E' || currentChar == 'I' || currentChar == 'U') {
                    sum += (int) currentChar * length;
                } else {
                    sum += (int) currentChar / length;
                }
            }
            names[i] = sum;
        }
        Arrays.sort(names);
        for (int elements : names) {
            System.out.println(elements);
        }


    }
}
