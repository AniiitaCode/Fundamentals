package Fundamentals.Fundamentals_4;

import java.util.Scanner;

public class RepeatString {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        int repeatText = Integer.parseInt(scanner.nextLine());

        getRepeatText(text, repeatText);
        System.out.println(getRepeatText(text, repeatText));



    }
    public static String getRepeatText(String text, int repeatText)  {
        String allText = "";
        for (int i = 1; i <= repeatText; i++) {
                 allText += text;
        }
        return allText ;
    }

}
