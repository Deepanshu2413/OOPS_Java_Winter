// Problem 3.12: Immutable Object Design
// Create an immutable EventRecord class with a private final Date field protected by defensive copies in constructor and getter.

import java.util.Date;
public final class ImmutableEvent {
    private final String title;
    private final Date when;
    public ImmutableEvent(String title, Date when) {
        this.title = title; this.when = new Date(when.getTime());
    }
    public Date getWhen() { return new Date(when.getTime()); }
    public static void main(String[] args) {
        Date d = new Date(100000L);
        ImmutableEvent ev = new ImmutableEvent("Exam", d); d.setTime(0L);
        System.out.println("Preserved time: " + ev.getWhen().getTime());
    }
}
