package Fundamentals.Fundamentals_3;

import java.util.Arrays;
import java.util.Scanner;

public class TheLift {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int personCounter = Integer.parseInt(scanner.nextLine());
        int[] freePlace = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();
        int placeRemainder = 0;
        for (int i = 0; i <= freePlace.length - 1; i++) {

            if (placeRemainder >= 4) {
                placeRemainder = 0;
            }


            if (freePlace[i] == 0) {
                if (personCounter >= 4) {
                    freePlace[i] = 4;
                    placeRemainder += 4;
                    personCounter -= 4;
                    continue;
                }
                if (personCounter == 3) {
                    freePlace[i] += 3;
                    placeRemainder += 3;
                    personCounter -= 3;
                    continue;
                }
                if (personCounter == 2) {
                    freePlace[i] += 2;
                    placeRemainder += 2;
                    personCounter -= 2;
                    continue;
                }
                if (personCounter == 1) {
                    freePlace[i] += 1;
                    placeRemainder += 1;
                    personCounter -= 1;
                    continue;
                }
            } else if (freePlace[i] == 1) {
                if (personCounter >= 3) {
                    freePlace[i] += 3;
                    placeRemainder += 3;
                    personCounter -= 3;
                    continue;
                }
                if (personCounter == 2) {
                    freePlace[i] += 2;
                    placeRemainder += 2;
                    personCounter -= 2;
                    continue;
                }
                if (personCounter == 1) {
                    freePlace[i] += 1;
                    placeRemainder += 1;
                    personCounter -= 1;
                    continue;
                }
            } else if (freePlace[i] == 2) {
                if (personCounter >= 2) {
                    freePlace[i] += 2;
                    placeRemainder += 2;
                    personCounter -= 2;
                    continue;
                }
                if (personCounter == 1) {
                    freePlace[i] += 1;
                    placeRemainder += 1;
                    personCounter -= 1;
                    continue;
                }
            } else if (freePlace[i] == 3) {
                if (personCounter >= 3) {
                    freePlace[i] += 1;
                    placeRemainder += 3;
                    personCounter -= 1;
                    continue;
                }
                if (personCounter == 2) {
                    freePlace[i] += 2;
                    placeRemainder += 2;
                    personCounter -= 2;
                    continue;
                }
                if (personCounter == 1) {
                    freePlace[i] += 1;
                    placeRemainder += 1;
                    personCounter -= 1;
                    continue;
                }
            } else if (freePlace[i] == 4) {
                continue;
            }
        }

        if (personCounter > 0) {
            System.out.printf("There isn't enough space! %d people in a queue!%n", personCounter);
            for (int wagon : freePlace) {
                System.out.print(wagon + " ");
            }
        } else if (personCounter == 0 && placeRemainder < 4) {
            System.out.println("The lift has empty spots!");
            for (int wagon : freePlace) {
                System.out.print(wagon + " ");
            }
        } else {
            for (int wagon : freePlace) {
                System.out.print(wagon + " ");
            }
        }


    }
}
