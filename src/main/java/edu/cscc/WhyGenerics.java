package edu.cscc;

import java.util.ArrayList;
import java.util.List;

/** Slide 3: the same bug, found at runtime vs. at compile time. */
public class WhyGenerics {
    @SuppressWarnings({"rawtypes", "unchecked"})
    public static void main(String[] args) {
        // Without generics: compiles (with a warning), fails at RUNTIME.
        List raw = new ArrayList();
        raw.add("Echo");
        raw.add(42);                         // compiles!
        try {
            String s = (String) raw.get(1);
        } catch (ClassCastException e) {
            System.out.println("raw list  -> " + e.getClass().getSimpleName() + " at runtime");
        }

        // With generics: the same mistake is a compile error (see errors/E00_AddWrongType.java).
        List<String> songs = new ArrayList<>();
        songs.add("Echo");
        // songs.add(42);                    // <- uncomment: compile error
        String s = songs.get(0);             // no cast needed
        System.out.println("generic list -> " + s);
    }
}
