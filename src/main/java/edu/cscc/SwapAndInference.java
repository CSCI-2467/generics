package edu.cscc;

import java.util.*;

/** Slides 4-5: generic method anatomy, type inference, the diamond, wrapper types. */
public class SwapAndInference {
    // <T> before the return type makes this a generic METHOD. T is the type PARAMETER.
    static <T> void swap(T[] arr, int i, int j) {
        T tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

    public static void main(String[] args) {
        String[] names = {"Ana", "Bo"};
        swap(names, 0, 1);                       // T inferred: String (the type ARGUMENT)
        System.out.println(Arrays.toString(names));

        Integer[] ids = {1, 2};
        swap(ids, 0, 1);                         // T inferred: Integer
        System.out.println(Arrays.toString(ids));

        SwapAndInference.<String>swap(names, 0, 1);   // explicit form, rarely needed
        System.out.println(Arrays.toString(names));

        //int[] raw = {1, 2}; swap(raw, 0, 1);  // compile error: int[] is not T[] (errors/E02)

        Map<String, List<Integer>> m = new HashMap<>();   // diamond: infer from the left side
        m.computeIfAbsent("a", k -> new ArrayList<>()).add(1);
        System.out.println(m);
    }
}
