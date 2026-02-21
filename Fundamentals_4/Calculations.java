package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class Calculations {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String command = scanner.nextLine();
        int numb1 = Integer.parseInt(scanner.nextLine());
        int numb2 = Integer.parseInt(scanner.nextLine());


        if (command.equals("add")) {
            getAddNumb1AndNumb2(numb1, numb2);
            System.out.println(getAddNumb1AndNumb2(numb1, numb2));

        }
        if (command.equals("multiply")) {
            getMultiplyNumb1AndNumb2(numb1, numb2);
            System.out.println(getMultiplyNumb1AndNumb2(numb1, numb2));

        }
        if (command.equals("subtract")) {
            getSubtractNumb1AndNumb2(numb1, numb2);
            System.out.println(getSubtractNumb1AndNumb2(numb1, numb2));

        }
        if (command.equals("divide")) {
            getDivideNumb1AndNumb2(numb1, numb2);
            System.out.println(getDivideNumb1AndNumb2(numb1, numb2));

        }

    }


    public static int getAddNumb1AndNumb2(int numb1, int numb2) {
        int result = numb1 + numb2;
        return result;
    }

    public static int getMultiplyNumb1AndNumb2(int numb1, int numb2) {
        int result = numb1 * numb2;
        return result;

    }

    public static int getSubtractNumb1AndNumb2(int numb1, int numb2) {
        int result = numb1 - numb2;
        return result;

    }

    public static int getDivideNumb1AndNumb2(int numb1, int numb2) {
        int result = numb1 / numb2;
        return result;

    }
}

