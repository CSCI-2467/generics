package edu.cscc;

import java.util.*;

/** Slides 10-11: natural order via Comparable, then Collections.sort. */
public class ComparableSort {
    public static void main(String[] args) {
        List<Song> songs = new ArrayList<>(List.of(
            new Song("Skyline", 215), new Song("Drift", 150),
            new Song("Anthem", 215), new Song("Echo", 180)));
        Collections.sort(songs);        // <T extends Comparable<? super T>> void sort(List<T>)
        songs.forEach(System.out::println);
        // Drift 150, Echo 180, Anthem 215, Skyline 215  (ties broken by title)

        // Why `a - b` is wrong:
        int a = Integer.MAX_VALUE, b = -1;
        System.out.println("a - b          = " + (a - b));               // -2147483648 (overflow)
        System.out.println("Integer.compare = " + Integer.compare(a, b)); // 1
    }
}
