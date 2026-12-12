// Problem 8.3: Structural Patterns
// Implement a simple Facade class HomeTheater hiding Amplifier and Screen startup calls behind watchMovie().

class Amp { void on() { System.out.print("Amp ON -> "); } }
class Screen { void down() { System.out.println("Screen Down"); } }
class TheaterFacade {
    private final Amp amp = new Amp(); private final Screen scr = new Screen();
    void watchMovie() { amp.on(); scr.down(); }
}
public class FacadeMini { public static void main(String[] args) { new TheaterFacade().watchMovie(); } }
