// Problem 8.5: Thread-Safe Singleton Implementation
// Implement a lazy, lock-free thread-safe Singleton using the Bill Pugh static inner Holder class.

class Settings {
    private Settings() {}
    private static class Holder { static final Settings INSTANCE = new Settings(); }
    static Settings get() { return Holder.INSTANCE; }
}
public class SingletonHolder {
    public static void main(String[] args) { System.out.println(Settings.get() == Settings.get()); }
}
