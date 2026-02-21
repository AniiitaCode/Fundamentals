package Fundamentals.Fundamentals_6.Articles;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String[] articleData = scanner.nextLine().split(", ");
        String title = articleData[0];
        String content = articleData[1];
        String author = articleData[2];

        int n = Integer.parseInt(scanner.nextLine());

        Article article = new Article(title, content, author);

        for (int i = 1; i <= n; i++) {
            String comm = scanner.nextLine();
            String[] commands = comm.split(": ");
            String command = commands[0];
            String newData = commands[1];

            if (command.equals("Edit")) {
                article.edit(newData);
            }

            if (command.equals("ChangeAuthor")) {
                article.changeAuthor(newData);
            }

            if (command.equals("Rename")) {
                article.rename(newData);
            }
        }


        System.out.printf("%s - %s: %s", article.getTitle(), article.getContent(), article.getAuthor());


    }
}
