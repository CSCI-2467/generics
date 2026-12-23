package edu.cscc;

/** Slide 10: a record that teaches itself a natural order (length, then title). */
public record Song(String title, int secs) implements Comparable<Song> {
    @Override
    public int compareTo(Song other) {
        int c = Integer.compare(secs, other.secs);      // never: secs - other.secs (overflow!)
        if (c != 0) return c;
        return title.compareTo(other.title);
    }
}
