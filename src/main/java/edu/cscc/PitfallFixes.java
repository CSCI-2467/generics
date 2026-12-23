package edu.cscc;

import java.util.*;
import java.util.function.Supplier;

/** Slide 16: the fix for each pitfall (the broken versions live in errors/). */
public class PitfallFixes {
    static <T> T make(Supplier<T> factory) { return factory.get(); }        // instead of new T()
    static void process(List<? extends Number> l) { System.out.println(l); } // instead of List<Number>
    static void a(List<String> l) {}
    static void b(List<Integer> l) {}                                       // rename instead of overloading
    static boolean isList(Object o) { return o instanceof List<?>; }        // instead of List<String>

    public static void main(String[] args) {
        System.out.println(make(StringBuilder::new).append("ok"));
        process(List.of(1, 2));
        List<Integer> ok = new ArrayList<>();                               // not List<int>
        ok.add(1);
        System.out.println(Integer.compare(3, 5));                          // not 3 - 5
        System.out.println(isList(ok));
        List<List<String>> nested = new ArrayList<>();                      // instead of new List<String>[2]
        System.out.println(nested);
    }
}
