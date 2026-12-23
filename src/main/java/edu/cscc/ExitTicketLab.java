package edu.cscc;

import java.util.*;

/**
 * Follow-up lab starter. Replace each TODO, then run. Expected output is in the comments.
 * 1) Pair as a generic record   2) bounded generic method   3) fix the three compile errors
 */
public class ExitTicketLab {
    // TODO 1: declare a generic record Pair<A, B> with components first and second
    record Pair<A, B>(A first, B second) {}

    // TODO 2: write <T extends Comparable<T>> T minOf(List<T> xs) that returns the smallest element
    static <T extends Comparable<T>> T minOf(List<T> xs) {
        T best = xs.get(0);
        for (T x : xs) if (x.compareTo(best) < 0) best = x;
        return best;
    }

    // TODO 3: make this accept List<Integer> AND List<Double> (read-only)
    static double total(List<? extends Number> xs) {
        double t = 0;
        for (Number n : xs) t += n.doubleValue();
        return t;
    }

    public static void main(String[] args) {
        System.out.println(new Pair<>("a", 1));                    // Pair[first=a, second=1]
        System.out.println(minOf(List.of(5, 2, 9)));               // 2
        System.out.println(minOf(List.of("pear", "apple")));       // apple
        System.out.println(total(List.of(1, 2)) + " " + total(List.of(0.5, 0.25)));   // 3.0 0.75
    }
}
