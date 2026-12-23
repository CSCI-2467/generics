package edu.cscc;

/** Slide 9: a generic CLASS declares its parameter after the class name. */
public class Locker<ItemType> {
    private ItemType contents;
    public void setContents(ItemType c) { contents = c; }
    public ItemType getContents() { return contents; }
}
