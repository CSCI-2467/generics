package edu.cscc;

/** Slides 7-8: bounds unlock methods; the compiler checks the call site. */
public class Bounds {
    static <T extends Number> double average(T[] a) {
        double sum = 0;
        for (T x : a) sum += x.doubleValue();    // only legal because of the bound
        return sum / a.length;
    }

    static <T extends Comparable<T>> T maxOf(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    // Multiple bounds: class first, then interfaces, joined with &.
    static <T extends Number & Comparable<T>> T bigger(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    public static void main(String[] args) {
        System.out.println(average(new Integer[]{2, 4, 9}));        // 5.0
        System.out.println(average(new Double[]{1.5, 2.5}));        // 2.0
        // average(new String[]{"a"});                              // compile error (errors/E03)

        System.out.println(maxOf("pear", "apple"));                 // pear
        System.out.println(maxOf(3, 7));                            // 7
        System.out.println(maxOf(new Song("Echo", 180), new Song("Drift", 150)));
        System.out.println(bigger(3, 7));                           // 7
    }
}
