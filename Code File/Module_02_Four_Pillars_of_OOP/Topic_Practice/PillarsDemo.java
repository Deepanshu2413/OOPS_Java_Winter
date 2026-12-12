// Problem 2.1: Introduction to the Four Pillars of OOP
// Model a small Notification abstraction demonstrating Encapsulation (private message), Inheritance (Email extends Notification), and Polymorphism (send()).

abstract class Msg {
    private final String body;
    Msg(String body) { this.body = body; }
    protected String getBody() { return body; }
    abstract void send();
}
class EmailMsg extends Msg {
    EmailMsg(String b) { super(b); }
    @Override void send() { System.out.println("Email: " + getBody()); }
}
public class PillarsDemo {
    public static void main(String[] args) { Msg m = new EmailMsg("Welcome"); m.send(); }
}
