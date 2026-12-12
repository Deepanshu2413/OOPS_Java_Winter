// Problem 2.8: Covariant Return Types
// Override a getInstance() method in DogFactory to return Dog instead of Animal without forcing the caller to cast.

class AnimalObj { String speak() { return "Sound"; } }
class DogObj extends AnimalObj { @Override String speak() { return "Woof"; } }
class AnimalFactory { AnimalObj create() { return new AnimalObj(); } }
class DogFactory extends AnimalFactory {
    @Override DogObj create() { return new DogObj(); } // covariant return
}
public class CovariantDemo {
    public static void main(String[] args) { DogObj d = new DogFactory().create(); System.out.println(d.speak()); }
}
