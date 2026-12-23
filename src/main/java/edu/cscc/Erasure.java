package edu.cscc;

import java.util.*;

/** Slide 6: generics exist only at compile time. */
public class Erasure {

    static <T extends Number> T first(List<T> xs) {
        return xs.get(0);
    }   // erased to: Number first(List)

    public static void main(String[] args) {
        boolean same = new ArrayList<String>().getClass() == new ArrayList<Integer>().getClass();
        System.out.println("ArrayList<String> and ArrayList<Integer> same class? " + same);   // true

        System.out.println(first(List.of(7, 8)));

        // Consequences (each is a compile error, see errors/):
        //   new T()                      E05   new T[5]                  E06
        //   x instanceof List<String>    E09   f(List<String>)/f(List<Integer>) clash   E08
        Object o = new ArrayList<String>();
        System.out.println(o instanceof List<?>);     // the legal form
    }
}
