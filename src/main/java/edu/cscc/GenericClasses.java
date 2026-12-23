package edu.cscc;

import java.util.*;

public class GenericClasses {
    public static void main(String[] args) {
        Locker<String> l = new Locker<>();
        l.setContents("key");
        // l.setContents(99);                 // compile error (errors/E04)
        System.out.println(l.getContents());

        // Locker<int> bad;                   // compile error: primitives not allowed (errors/E07)
        Locker<Integer> n = new Locker<>();
        n.setContents(99);                    // autoboxed
        System.out.println(n.getContents());

        Ticket<String, Double> t = new Ticket<>("Concert", 49.5);
        System.out.println(t);

        // Built-in generics you already use: List<E>, Map<K,V>, Optional<T>
        Map<String, Optional<Integer>> m = Map.of("a", Optional.of(1));
        System.out.println(m);
    }
}
