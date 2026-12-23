package edu.cscc;

/** Slide 9: a class may have several type parameters. */
public class Ticket<EventType, PriceType extends Number> {
    private final EventType event;
    private final PriceType price;
    public Ticket(EventType event, PriceType price) { this.event = event; this.price = price; }
    public EventType event() { return event; }
    public PriceType price() { return price; }
    @Override public String toString() { return event + " @ " + price; }
}
