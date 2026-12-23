package edu.cscc;

import java.util.*;

/** Slide 12: many orders, built from lambdas and method references. */
public class Comparator {
    public static void main(String[] args) {
        List<Song> songs = new ArrayList<>(List.of(
            new Song("Anthem", 215), new Song("Drift", 150),
            new Song("Echo", 180), new Song("Skyline", 215)));

        songs.sort(java.util.Comparator.comparingInt(Song::secs).reversed().thenComparing(Song::title));
        System.out.println("longest first, ties by title: " + songs);

        songs.sort(java.util.Comparator.comparing(Song::title));
        System.out.println("by title:                     " + songs);

        // Exercise from the slide: shortest first, ties by title Z to A
        songs.sort(java.util.Comparator.comparingInt(Song::secs)
                             .thenComparing(Song::title, java.util.Comparator.reverseOrder()));
        System.out.println("shortest first, title Z-A:    " + songs);

        // Same thing as a lambda instead of a method reference:
        songs.sort((x, y) -> Integer.compare(y.secs(), x.secs()));
        System.out.println("lambda, longest first:        " + songs);
    }
}
