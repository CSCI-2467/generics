package edu.cscc;

import java.util.*;

/** Slides 13-14: invariance, then PECS (Producer Extends, Consumer Super). */
public class Wildcards {
    // PRODUCER: we only READ numbers out of it -> ? extends
    static double sum(Collection<? extends Number> nums) {
        double t = 0;
        for (Number n : nums) t += n.doubleValue();
        // nums.add(1);                               // compile error (errors/E11)
        return t;
    }

    // CONSUMER: we only WRITE Integers into it -> ? super
    static void fill(List<? super Integer> sink, int n) {
        for (int i = 1; i <= n; i++) sink.add(i);
        // Integer x = sink.get(0);                   // compile error (errors/E12)
    }

    // BOTH in one signature: src produces (extends), dst consumes (super)
    static <T> void copy(List<? super T> dst, List<? extends T> src) {
        for (T t : src) dst.add(t);
    }

    public static void main(String[] args) {
        List<Integer> li = List.of(1, 2, 3);
        // List<Number> ln = li;                      // compile error: invariance (errors/E01)
        System.out.println(sum(li));                          // 6.0
        System.out.println(sum(List.of(1.5, 2.5)));           // 4.0

        List<Number> nums = new ArrayList<>();
        List<Object> objs = new ArrayList<>();
        fill(nums, 3);
        fill(objs, 2);
        System.out.println(nums + " " + objs);

        List<Number> dst = new ArrayList<>();
        copy(dst, li);
        copy(dst, List.of(1.5, 2.5));
        System.out.println(dst);

        // Arrays are covariant (and unsafe) -- generics are not:
        Object[] arr = new String[1];
        try { arr[0] = 42; } catch (ArrayStoreException e) { System.out.println("array: ArrayStoreException at runtime"); }
    }
}
