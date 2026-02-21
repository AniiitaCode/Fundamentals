package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class AddAndSubtract {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int numb1 = Integer.parseInt(scanner.nextLine());
        int numb2 = Integer.parseInt(scanner.nextLine());
        int numb3 = Integer.parseInt(scanner.nextLine());

        //getSumNumb1AndNumb2(numb1, numb2);
        printResult(getSumNumb1AndNumb2(numb1, numb2), numb3);


    }

    public static int getSumNumb1AndNumb2(int numb1, int numb2) {
        return numb1 + numb2;
    }

    public static void printResult(int getSumNumb1AndNumb2, int numb3) {
        System.out.println(getSumNumb1AndNumb2 - numb3);
    }
}
