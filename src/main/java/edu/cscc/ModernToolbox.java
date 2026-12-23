package edu.cscc;

import java.util.*;
import java.util.Comparator;
import java.util.function.Function;

/** Slide 15: generic record, var, Optional<T>, Function<T,R>. (Java 16+) */
public class ModernToolbox {
    record Pair<A, B>(A first, B second) {}

    static Optional<Song> longest(List<Song> songs) {
        return songs.stream().max(Comparator.comparingInt(Song::secs));
    }

    static <T, R> List<R> mapAll(List<T> in, Function<? super T, ? extends R> f) {
        List<R> out = new ArrayList<>();
        for (T t : in) out.add(f.apply(t));
        return out;
    }

    public static void main(String[] args) {
        var p = new Pair<>("Echo", 180);                 // Pair<String,Integer>
        System.out.println(p + " -> " + p.first() + ", " + p.second());

        var songs = new ArrayList<>(List.of(new Song("Echo", 180), new Song("Anthem", 215)));  // ArrayList<Song>
        var oops = new ArrayList<>();                    // ArrayList<Object>! var removes repetition, not thinking
        oops.add("s"); oops.add(1);
        System.out.println(oops);

        System.out.println(longest(songs).map(Song::title).orElse("none"));         // Anthem
        System.out.println(longest(List.of()).map(Song::title).orElse("none"));     // none

        System.out.println(mapAll(List.of("a", "bb", "ccc"), String::length));      // [1, 2, 3]
    }
}
