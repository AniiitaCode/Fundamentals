package Fundamentals.Fundamentals_6;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SongMain {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());

        List<Songs> songs = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            String[] songsArg = scanner.nextLine().split("_");
            String songType = songsArg[0];
            String name = songsArg[1];
            String time = songsArg[2];

            Songs song = new Songs(songType, name, time);

            songs.add(song);
        }

        String filter = scanner.nextLine();
        boolean shouldFilter = !filter.equals("all");

        for (Songs song : songs) {
            if (!shouldFilter) {
                System.out.println(song.getName());
            } else if (song.getTypeList().equals(filter)) {
                System.out.println(song.getName());
            }
        }


    }
}
