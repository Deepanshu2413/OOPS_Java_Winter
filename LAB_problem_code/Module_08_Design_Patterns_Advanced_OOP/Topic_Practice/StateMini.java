// Problem 8.7: Strategy vs State
// Model a TrafficSignal State transition (Red -> Green -> Red) where each state sets the next state.

interface SigState { void next(TrafficSig s); String color(); }
class RedSig implements SigState {
    public void next(TrafficSig s) { s.state = new GreenSig(); }
    public String color() { return "RED"; }
}
class GreenSig implements SigState {
    public void next(TrafficSig s) { s.state = new RedSig(); }
    public String color() { return "GREEN"; }
}
class TrafficSig { SigState state = new RedSig(); void flip() { state.next(this); } }
public class StateMini {
    public static void main(String[] args) {
        TrafficSig s = new TrafficSig(); System.out.print(s.state.color()); s.flip(); System.out.println(" -> " + s.state.color());
    }
}
